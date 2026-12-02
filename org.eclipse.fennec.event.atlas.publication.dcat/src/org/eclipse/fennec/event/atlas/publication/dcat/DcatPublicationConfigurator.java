/**
 * Copyright (c) 2012 - 2026 Data In Motion and others.
 * All rights reserved.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     Data In Motion - initial API and implementation
 */
package org.eclipse.fennec.event.atlas.publication.dcat;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.eclipse.fennec.dcat.atlas.client.api.DcatAtlasClient;
import org.eclipse.fennec.dcat.atlas.client.api.DcatCollection;
import org.eclipse.fennec.dcat.atlas.client.api.DcatModelConstraintException;
import org.eclipse.fennec.dcat.atlas.client.api.DcatShaclException;
import org.eclipse.fennec.dcat.atlas.client.api.DeleteMode;
import org.eclipse.fennec.dcat.atlas.client.api.NotFoundException;
import org.eclipse.fennec.emf.osgi.eobject.registry.EObjectRegistryConstants;
import org.eclipse.fennec.emf.osgi.eobject.registry.EObjectRegistryEntry;
import org.eclipse.fennec.emf.osgi.eobject.registry.EObjectRegistryListener;
import org.eclipse.fennec.event.atlas.deployment.PublicationHandler;
import org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.DatasetPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.DistributionPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.PublicationPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.ServicePlan;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.ConfigurationPolicy;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;
import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.Designate;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

/**
 * Keeps this runtime's northbound interfaces registered with a DCAT.Atlas portal, from the
 * publication section of an {@link EventAtlasDeployment}.
 * <p>
 * <b>It is a second listener on the deployment registry, and it writes no ConfigAdmin.</b> The
 * model arrives exactly as it does for {@code DeploymentConfigurator} - as content of the named
 * EObject registry {@code event-atlas-deployment} - so a {@code FileEObjectProvider} or an
 * {@code AtlasEObjectProvider} feeds both without any extra wiring. Because this component claims
 * no PID, the deployment model's one-writer-per-PID rule is untouched.
 * <p>
 * <b>The portal is never on the critical path.</b> All portal I/O runs on one worker thread off
 * the registry callbacks, and the runtime ingests and serves regardless of whether the portal
 * answers. Failures are handled on their merits: a SHACL or model-constraint refusal means the
 * declaration is wrong, is logged and is not retried until the model changes; anything else -
 * transport, a conflict from a concurrent writer - is retried on a fixed interval, and the next
 * unconditional sync re-asserts our truth.
 * <p>
 * <b>A sync is all-or-nothing per deployment.</b> If any portal a plan needs has no ready client,
 * nothing is written and the whole pass is retried. Publishing half a deployment would leave
 * dangling {@code servesDataset} links and make the leftover bookkeeping lie.
 * <p>
 * A deployment that leaves the registry is <b>withdrawn</b> from the portal. Component shutdown is
 * not withdrawal: a stopping runtime leaves its portal entries alone, the same way
 * {@code DeploymentConfigurator} leaves its configurations alone.
 */
// Both services are declared explicitly: the registry listener is what makes the model arrive,
// and the PublicationHandler marker is what lets DeploymentConfigurator notice that a declared
// publication HAS a carrier. Without the marker, a runtime missing this configuration would
// publish nothing in complete silence - which is exactly what configuration-policy=require buys
// and what this gives back.
@Component(immediate = true, configurationPid = DcatPublicationConfigurator.PID, //
		configurationPolicy = ConfigurationPolicy.REQUIRE, //
		service = { EObjectRegistryListener.class, PublicationHandler.class }, //
		property = { EObjectRegistryConstants.EMF_EOBJECT_REGISTRY_NAME + "=event-atlas-deployment",
				PublicationHandler.HANDLER_PROPERTY + "=" + DcatPublicationConfigurator.KIND })
@Designate(ocd = DcatPublicationConfigurator.Config.class)
public class DcatPublicationConfigurator implements EObjectRegistryListener, PublicationHandler {

	/** Component and configuration PID. */
	public static final String PID = "event.atlas.publication.dcat";

	/** The kind of publication this handler performs. */
	public static final String KIND = "dcat";

	@ObjectClassDefinition(name = "Event Atlas DCAT Publication", //
			description = "Publishes the northbound interfaces and datasets a deployment model declares to a "
					+ "DCAT.Atlas portal. The portal endpoint itself is the dcat.atlas client's factory "
					+ "configuration (PID org.eclipse.fennec.dcat.atlas.client).")
	@interface Config {

		@AttributeDefinition(name = "Public base URL", required = false, //
				description = "The address this runtime is reachable under from the portal's consumers, "
						+ "e.g. https://sensors.example.org - the host, without a mount prefix: the context "
						+ "path and REST path of the deployment's http section are appended. Deployment "
						+ "configuration, because a runtime behind a proxy cannot know it. An interface that "
						+ "declares its own endpointUrl does not need it.")
		String public_base_url() default "";

		@AttributeDefinition(name = "Retry interval (ms)", //
				description = "Delay before a transiently failed portal registration is retried.")
		long retry_interval_ms() default 30_000L;

		@AttributeDefinition(name = "Reclaim delay (ms)", //
				description = "How long after activation the reclaim pass waits before asking the portal what "
						+ "this system manages. It is a settle time, not a timeout: whatever has not reached "
						+ "the deployment registry by then looks like a model that no longer declares it, and "
						+ "is deleted from the portal (the next pass publishes it again). Raise it where the "
						+ "deployment comes from a Model Atlas rather than a file.")
		long reclaim_delay_ms() default 30_000L;
	}

	private static final Logger logger = Logger.getLogger(DcatPublicationConfigurator.class.getName());

	/** A client and the portal name it answers to. */
	private record PortalClient(String portal, DcatAtlasClient client) {
	}

	/** One entity this deployment put into one portal, kept so it can be taken out again. */
	private record PortalRef(String portal, String id) {
	}

	/** What the portals currently hold for one deployment. */
	private record Published(Set<PortalRef> services, Set<PortalRef> datasets) {
	}

	/**
	 * Bound clients. A multiple dynamic reference, so method injection into a final
	 * CopyOnWriteArrayList: the list is read on the worker thread while DS binds on another, and
	 * it holds one entry per configured portal - a handful at most, so the keyed lookup scans it
	 * rather than keeping a second map that would have to be kept consistent with it.
	 */
	private final List<PortalClient> clients = new CopyOnWriteArrayList<>();

	// deployments, their published state and their generations: all guarded by this
	private final Map<String, EventAtlasDeployment> deployments = new LinkedHashMap<>();
	private final Map<String, Published> published = new LinkedHashMap<>();
	private final Map<String, Long> generations = new LinkedHashMap<>();

	private volatile Config config;
	private volatile ScheduledExecutorService worker;
	private volatile boolean closing;

	/** The reclaim pass runs once per activation; the running case needs no portal round trip. */
	private volatile boolean reclaimed;

	@Activate
	public DcatPublicationConfigurator(Config config) {
		this.config = config;
		this.worker = Executors.newSingleThreadScheduledExecutor(runnable -> {
			Thread thread = new Thread(runnable, "event-atlas-dcat-publication");
			thread.setDaemon(true);
			return thread;
		});
		scheduleReclaim(config);
	}

	@Modified
	void modified(Config config) {
		this.config = config;
		// The public base URL feeds every derived endpoint URL, so a change re-plans everything.
		resyncAll();
		// A pass that already ran is not repeated: from then on the in-memory record is right.
		if (!reclaimed) {
			scheduleReclaim(config);
		}
	}

	@Deactivate
	void deactivate() {
		closing = true;
		ScheduledExecutorService running = worker;
		worker = null;
		if (running != null) {
			running.shutdownNow();
		}
		// Portal entries are deliberately NOT withdrawn here: a bundle refresh would empty the
		// city's catalog, and the entries describe a runtime that is coming back.
	}

	// --- DS references ------------------------------------------------------

	@Reference(cardinality = ReferenceCardinality.MULTIPLE, policy = ReferencePolicy.DYNAMIC)
	void addDcatAtlasClient(DcatAtlasClient client, Map<String, Object> properties) {
		clients.add(new PortalClient(portalOf(properties), client));
		resyncAll();
	}

	void removeDcatAtlasClient(DcatAtlasClient client, Map<String, Object> properties) {
		if (clients.removeIf(bound -> bound.client() == client) && !closing) {
			resyncAll();
		}
	}

	private static String portalOf(Map<String, Object> properties) {
		Object portal = properties.get("dcat.portal");
		return portal instanceof String name ? name : "";
	}

	@Override
	public String kind() {
		return KIND;
	}

	// --- registry callbacks -------------------------------------------------

	@Override
	public void entryAdded(EObjectRegistryEntry entry) {
		submit(entry, false);
	}

	@Override
	public void entryUpdated(EObjectRegistryEntry entry, EObjectRegistryEntry oldEntry) {
		submit(entry, false);
	}

	@Override
	public void entryRemoved(EObjectRegistryEntry entry) {
		submit(entry, true);
	}

	private void submit(EObjectRegistryEntry entry, boolean removal) {
		if (!(entry.object() instanceof EventAtlasDeployment deployment)) {
			logger.log(Level.FINE, () -> "Ignoring registry entry '" + entry.key()
					+ "' - not an EventAtlasDeployment but " + entry.object().eClass().getName());
			return;
		}
		String deploymentId = entry.key();
		long generation;
		synchronized (this) {
			if (removal) {
				deployments.remove(deploymentId);
			} else {
				deployments.put(deploymentId, deployment);
			}
			generation = generations.merge(deploymentId, 1L, Long::sum);
		}
		execute(() -> {
			if (removal) {
				withdraw(deploymentId, generation);
			} else {
				sync(deploymentId, generation);
			}
		});
	}

	/** Re-plans every known deployment, after a configuration change or a client coming or going. */
	private void resyncAll() {
		List<String> ids;
		Map<String, Long> current = new LinkedHashMap<>();
		synchronized (this) {
			ids = new ArrayList<>(deployments.keySet());
			ids.forEach(id -> current.put(id, generations.merge(id, 1L, Long::sum)));
		}
		ids.forEach(id -> execute(() -> sync(id, current.get(id))));
	}

	private void execute(Runnable task) {
		ScheduledExecutorService executor = worker;
		if (executor == null || closing) {
			return;
		}
		try {
			executor.execute(() -> {
				try {
					task.run();
				} catch (RuntimeException e) {
					logger.log(Level.SEVERE, e, () -> "DCAT publication task failed");
				}
			});
		} catch (java.util.concurrent.RejectedExecutionException shuttingDown) {
			// deactivation raced this submission; nothing to publish any more
		}
	}

	// --- worker side (one thread) -------------------------------------------

	private void sync(String deploymentId, long expectedGeneration) {
		EventAtlasDeployment deployment;
		Config currentConfig = config;
		synchronized (this) {
			if (closing || !isCurrent(deploymentId, expectedGeneration)) {
				return;
			}
			deployment = deployments.get(deploymentId);
		}
		if (deployment == null) {
			return;
		}

		PublicationPlan plan = DcatMapper.plan(deployment, currentConfig.public_base_url());
		plan.problems().forEach(problem -> logger.warning("DCAT publication of '" + deploymentId + "': " + problem));
		if (plan.isEmpty()) {
			// Nothing declared, or everything refused: withdraw whatever a previous pass left, and
			// forget it - otherwise the next pass would try to delete the same entities again.
			withdrawLeftovers(deploymentId, Set.of(), Set.of());
			synchronized (this) {
				published.remove(deploymentId);
			}
			return;
		}

		Map<String, DcatAtlasClient> byPortal = new LinkedHashMap<>();
		for (String portal : plan.portals()) {
			DcatAtlasClient client = clientFor(portal, deploymentId);
			if (client == null) {
				scheduleRetry(deploymentId, expectedGeneration, currentConfig);
				return;
			}
			if (!client.ready()) {
				logger.warning("DCAT publication of '" + deploymentId + "': portal '" + portal
						+ "' is not ready, retrying in " + currentConfig.retry_interval_ms() + " ms");
				scheduleRetry(deploymentId, expectedGeneration, currentConfig);
				return;
			}
			byPortal.put(portal, client);
		}

		try {
			register(plan, byPortal);
			Set<PortalRef> services = new LinkedHashSet<>();
			plan.services().forEach(service -> services.add(new PortalRef(service.portal(), service.serviceId())));
			Set<PortalRef> datasets = new LinkedHashSet<>();
			plan.datasets().forEach(dataset -> datasets.add(new PortalRef(dataset.portal(), dataset.datasetId())));
			withdrawLeftovers(deploymentId, services, datasets);
			synchronized (this) {
				published.put(deploymentId, new Published(services, datasets));
			}
			logger.info(() -> "DCAT publication of '" + deploymentId + "': " + plan.services().size()
					+ " data service(s), " + plan.datasets().size() + " dataset(s) published");
		} catch (DcatShaclException | DcatModelConstraintException refused) {
			logger.severe("The portal refused the DCAT publication of '" + deploymentId
					+ "' - the declaration is wrong, not retrying until it changes: " + refused.getMessage());
		} catch (RuntimeException transientFailure) {
			logger.log(Level.WARNING, transientFailure,
					() -> "DCAT publication of '" + deploymentId + "' failed, retrying in "
							+ currentConfig.retry_interval_ms() + " ms");
			scheduleRetry(deploymentId, expectedGeneration, currentConfig);
		}
	}

	/**
	 * Registers everything and then asserts the membership links, in full, on every sync - the
	 * portal's PUT replaces a resource and drops its containment and membership, so the links have
	 * to be re-stated rather than assumed.
	 */
	private void register(PublicationPlan plan, Map<String, DcatAtlasClient> byPortal) {
		for (ServicePlan service : plan.services()) {
			byPortal.get(service.portal()).registerDataService(service.serviceId(), service.dcatService());
		}
		for (DatasetPlan dataset : plan.datasets()) {
			DcatAtlasClient client = byPortal.get(dataset.portal());
			client.registerDataset(dataset.datasetId(), dataset.dcatDataset());
			for (DistributionPlan distribution : dataset.distributions()) {
				client.registerDistribution(dataset.datasetId(), distribution.distributionId(),
						distribution.dcatDistribution());
			}
		}
		for (ServicePlan service : plan.services()) {
			byPortal.get(service.portal()).linkDataServiceToCatalog(service.catalog(), service.serviceId());
		}
		for (DatasetPlan dataset : plan.datasets()) {
			DcatAtlasClient client = byPortal.get(dataset.portal());
			client.linkDatasetToCatalog(dataset.catalog(), dataset.datasetId());
			for (String serviceId : dataset.serviceIds()) {
				client.linkDatasetToDataService(serviceId, dataset.datasetId());
			}
			for (DistributionPlan distribution : dataset.distributions()) {
				client.linkAccessService(dataset.datasetId(), distribution.distributionId(),
						distribution.serviceId());
			}
		}
	}

	/**
	 * Removes what an earlier pass published and this one no longer asks for. This is what retires
	 * the single coarse dataset of a pre-category deployment when it is replaced by one dataset per
	 * category, with no manual step.
	 */
	private void withdrawLeftovers(String deploymentId, Set<PortalRef> services, Set<PortalRef> datasets) {
		Published previous;
		synchronized (this) {
			previous = published.get(deploymentId);
		}
		if (previous == null) {
			return;
		}
		previous.datasets().stream().filter(ref -> !datasets.contains(ref))
				.forEach(ref -> deleteQuietly(ref, DcatCollection.DATASETS, deploymentId));
		previous.services().stream().filter(ref -> !services.contains(ref))
				.forEach(ref -> deleteQuietly(ref, DcatCollection.DATA_SERVICES, deploymentId));
	}

	private void withdraw(String deploymentId, long expectedGeneration) {
		Published record;
		synchronized (this) {
			if (closing || !isCurrent(deploymentId, expectedGeneration)) {
				return;
			}
			record = published.remove(deploymentId);
		}
		if (record == null) {
			return;
		}
		// Datasets first: a data service still referenced by a dataset would need a cascade the
		// portal reports as a rewrite of somebody else's resource.
		record.datasets().forEach(ref -> deleteQuietly(ref, DcatCollection.DATASETS, deploymentId));
		record.services().forEach(ref -> deleteQuietly(ref, DcatCollection.DATA_SERVICES, deploymentId));
		logger.info(() -> "DCAT publication of '" + deploymentId + "' withdrawn: " + record.datasets().size()
				+ " dataset(s), " + record.services().size() + " data service(s) deleted");
	}

	private void deleteQuietly(PortalRef ref, DcatCollection collection, String deploymentId) {
		DcatAtlasClient client = clientFor(ref.portal(), deploymentId);
		if (client == null) {
			return;
		}
		deleteQuietly(client, ref, collection);
	}

	private void deleteQuietly(DcatAtlasClient client, PortalRef ref, DcatCollection collection) {
		try {
			client.delete(collection, ref.id(), DeleteMode.CASCADE);
		} catch (NotFoundException alreadyGone) {
			// withdrawal is idempotent: what is not there needs no removing
		} catch (RuntimeException e) {
			logger.log(Level.WARNING, e,
					() -> "Could not delete " + collection + " '" + ref.id() + "' from portal '" + ref.portal() + "'");
		}
	}

	/**
	 * The client for a portal: the one bound under that name, or the single bound client when the
	 * publication names no portal. No client at all is a wait, not an error - the portal is
	 * deployment configuration that may simply not be there yet. An unnamed portal with several
	 * clients is the one case no deployment can resolve.
	 */
	private DcatAtlasClient clientFor(String portal, String deploymentId) {
		String wanted = portal == null ? "" : portal.trim();
		if (!wanted.isEmpty()) {
			DcatAtlasClient found = clients.stream().filter(bound -> wanted.equals(bound.portal()))
					.map(PortalClient::client).findFirst().orElse(null);
			if (found == null) {
				logger.warning("DCAT publication of '" + deploymentId + "': no dcat.atlas client for portal '"
						+ wanted + "' is configured (yet)");
			}
			return found;
		}
		if (clients.size() == 1) {
			return clients.get(0).client();
		}
		if (clients.isEmpty()) {
			logger.warning("DCAT publication of '" + deploymentId + "': no dcat.atlas client is configured (yet)");
			return null;
		}
		logger.severe("DCAT publication of '" + deploymentId + "': the publication names no portal but "
				+ clients.size() + " clients are configured - set DcatPublication.portal");
		return null;
	}

	// --- reclaiming a previous run's entries --------------------------------

	/**
	 * What this handler published is kept in memory, so a restart starts out believing it published
	 * nothing: an entry the model dropped while the runtime was down would stay in the catalogue for
	 * ever. This pass asks the portal instead - which of its entries carry this system's
	 * {@code managedBy} - and deletes the ones the current plan does not account for.
	 * <p>
	 * <b>The identity is the portal's answer, not a setting of ours.</b> {@code GET /whoami} reports
	 * which caller the portal makes of this client, which is what its writes were stamped with - and
	 * that is not always the {@code caller.system} the client is configured with, because a policy
	 * enforcement point in front of the portal is allowed to overwrite the header it travels in.
	 * Asking removes the second place the identity used to be configured (a {@code managed.by} of
	 * our own), and with it the failure mode that had no symptom: a value that disagreed with the
	 * client's simply found nothing and looked like a runtime that had published nothing yet.
	 * <p>
	 * It runs once, on a delay, because the registry delivers deployments one at a time and has no
	 * "initial load done" callback: anything not yet published when the pass runs looks like an
	 * entry the model no longer declares. Deleting one is recoverable - the deployment's own sync
	 * publishes it again - while never reclaiming is not, so the delay is a knob rather than a
	 * guess. A pass that cannot reach every portal does nothing at all and is retried: a partial
	 * view of what this system manages would delete the part it could not see.
	 */
	private void scheduleReclaim(Config currentConfig) {
		ScheduledExecutorService executor = worker;
		if (executor == null || closing) {
			return;
		}
		try {
			executor.schedule(this::reclaim, currentConfig.reclaim_delay_ms(), TimeUnit.MILLISECONDS);
		} catch (java.util.concurrent.RejectedExecutionException shuttingDown) {
			// deactivation raced the first pass
		}
	}

	private void reclaim() {
		Config currentConfig = config;
		if (closing || reclaimed) {
			return;
		}
		List<PortalClient> bound = List.copyOf(clients);
		if (bound.isEmpty()) {
			logger.warning("DCAT reclaim: no dcat.atlas client is configured (yet), retrying in "
					+ currentConfig.retry_interval_ms() + " ms");
			retryReclaim(currentConfig);
			return;
		}

		// What this runtime currently holds, grouped by the client that holds it: a published
		// entry names its portal the way the *deployment* does, which need not be the name the
		// client is bound under - an unnamed portal resolves to the single bound client. Grouping
		// by the resolved client is what makes the two comparable.
		Map<DcatAtlasClient, Set<String>> keepServices = new IdentityHashMap<>();
		Map<DcatAtlasClient, Set<String>> keepDatasets = new IdentityHashMap<>();
		Map<String, Published> snapshot;
		synchronized (this) {
			snapshot = new LinkedHashMap<>(published);
		}
		for (Map.Entry<String, Published> held : snapshot.entrySet()) {
			if (!collect(held.getValue().services(), held.getKey(), keepServices)
					|| !collect(held.getValue().datasets(), held.getKey(), keepDatasets)) {
				retryReclaim(currentConfig);
				return;
			}
		}

		int deleted = 0;
		try {
			for (PortalClient portal : bound) {
				if (!portal.client().ready()) {
					logger.warning("DCAT reclaim: portal '" + portal.portal() + "' is not ready, retrying in "
							+ currentConfig.retry_interval_ms() + " ms");
					retryReclaim(currentConfig);
					return;
				}
				String system = identityOf(portal);
				if (system == null) {
					// Nothing this portal holds is marked as ours, so there is nothing to reclaim
					// there and nothing a retry would change. Said once, in identityOf, and the
					// other portals are still swept.
					continue;
				}
				// Datasets first, for the reason withdrawal does it: a data service a dataset still
				// points at cannot go first.
				deleted += reclaimCollection(portal, DcatCollection.DATASETS, system, keepDatasets);
				deleted += reclaimCollection(portal, DcatCollection.DATA_SERVICES, system, keepServices);
			}
		} catch (RuntimeException transientFailure) {
			logger.log(Level.WARNING, transientFailure, () -> "DCAT reclaim failed, retrying in "
					+ currentConfig.retry_interval_ms() + " ms");
			retryReclaim(currentConfig);
			return;
		}

		reclaimed = true;
		int removed = deleted;
		logger.info(() -> "DCAT reclaim: " + removed + " entry/entries of an earlier run deleted");
	}

	/**
	 * The identity this portal resolves us to, or {@code null} when it resolves us to none.
	 * <p>
	 * Both {@code null} cases are permanent for this activation, so they are reported rather than
	 * retried, and they are reported apart because the remedies differ. <b>No identity</b> means the
	 * header carrying {@code caller.system} did not arrive, or arrived under a name this portal does
	 * not read - so our writes were never stamped, and a sweep would be asking about a system that
	 * does not exist. <b>No {@code /whoami} at all</b> means the portal predates the endpoint; the
	 * client refuses to guess an identity for the same reason, since the alternative is an empty
	 * answer that reads exactly like "this runtime has published nothing".
	 */
	private String identityOf(PortalClient portal) {
		try {
			return portal.client().whoami() //
					.map(String::trim) //
					.filter(system -> !system.isEmpty()) //
					.orElseGet(() -> {
						logger.warning("DCAT reclaim: portal '" + portal.portal()
								+ "' resolves this runtime to no identity, so nothing it holds is marked as "
								+ "ours and an earlier run's leftovers cannot be found. Set caller.system on "
								+ "this portal's org.eclipse.fennec.dcat.atlas.client configuration, and check "
								+ "it travels in the header GET /whoami reports.");
						return null;
					});
		} catch (NotFoundException noWhoami) {
			logger.warning("DCAT reclaim: portal '" + portal.portal() + "' serves no /whoami, so it predates "
					+ "managed-by bookkeeping and cannot say what this runtime published. Entries of an "
					+ "earlier run stay there until the portal is updated.");
			return null;
		}
	}

	/** Resolves the client behind each ref; {@code false} when one of them is not bound. */
	private boolean collect(Set<PortalRef> refs, String deploymentId, Map<DcatAtlasClient, Set<String>> into) {
		for (PortalRef ref : refs) {
			DcatAtlasClient client = clientFor(ref.portal(), deploymentId);
			if (client == null) {
				return false;
			}
			into.computeIfAbsent(client, key -> new HashSet<>()).add(ref.id());
		}
		return true;
	}

	private int reclaimCollection(PortalClient portal, DcatCollection collection, String system,
			Map<DcatAtlasClient, Set<String>> keep) {
		Set<String> mine = keep.getOrDefault(portal.client(), Set.of());
		int deleted = 0;
		for (String id : portal.client().idsManagedBy(collection)) {
			if (mine.contains(id)) {
				continue;
			}
			logger.info("DCAT reclaim: deleting " + collection + " '" + id + "' from portal '" + portal.portal()
					+ "' - managed by '" + system + "', declared by no current deployment");
			deleteQuietly(portal.client(), new PortalRef(portal.portal(), id), collection);
			deleted++;
		}
		return deleted;
	}

	private void retryReclaim(Config currentConfig) {
		ScheduledExecutorService executor = worker;
		if (executor == null || closing) {
			return;
		}
		try {
			executor.schedule(this::reclaim, currentConfig.retry_interval_ms(), TimeUnit.MILLISECONDS);
		} catch (java.util.concurrent.RejectedExecutionException shuttingDown) {
			// deactivation raced the retry
		}
	}

	private void scheduleRetry(String deploymentId, long expectedGeneration, Config currentConfig) {
		ScheduledExecutorService executor = worker;
		if (executor == null || closing) {
			return;
		}
		try {
			executor.schedule(() -> sync(deploymentId, expectedGeneration), currentConfig.retry_interval_ms(),
					TimeUnit.MILLISECONDS);
		} catch (java.util.concurrent.RejectedExecutionException shuttingDown) {
			// deactivation raced the retry
		}
	}

	/** A retry or a queued pass that a newer one has overtaken does nothing. */
	private boolean isCurrent(String deploymentId, long expectedGeneration) {
		Long generation = generations.get(deploymentId);
		return generation != null && generation == expectedGeneration;
	}
}
