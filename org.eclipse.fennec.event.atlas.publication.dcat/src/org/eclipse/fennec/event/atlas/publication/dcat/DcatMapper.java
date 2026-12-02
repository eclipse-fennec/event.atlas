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

import static org.eclipse.fennec.event.atlas.publication.dcat.DcatResourceMetadata.blankToNull;
import static org.eclipse.fennec.event.atlas.publication.dcat.DcatResourceMetadata.identifier;
import static org.eclipse.fennec.event.atlas.publication.dcat.DcatResourceMetadata.language;
import static org.eclipse.fennec.event.atlas.publication.dcat.DcatResourceMetadata.literal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.eclipse.fennec.event.atlas.model.deployment.DcatPublication;
import org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment;
import org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind;
import org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset;

import dcat.DcatFactory;
import terms.LicenseDocument;
import terms.TermsFactory;

/**
 * Turns the publication section of an {@link EventAtlasDeployment} into the DCAT entities a portal
 * expects: each published {@link NorthboundInterface} becomes a {@code dcat:DataService}, each
 * published {@link PublishedDataset} a {@code dcat:Dataset} with one {@code dcat:Distribution} per
 * serving interface.
 * <p>
 * <b>Pure, and that is the point.</b> Nothing here talks to a portal, a framework or a clock, so
 * every refusal is pinnable in a plain unit test - the same split that makes
 * {@code DeploymentPlanner} testable.
 * <p>
 * <b>Refusals are collected, not thrown.</b> One misdeclared interface skips itself and leaves the
 * rest of the deployment publishable, exactly as a wrong section of a deployment model does not
 * stop the others. This differs from the data.atlas twin, which plans one provider at a time and
 * can afford to throw; here one model carries every interface of the runtime.
 * <p>
 * A {@code dcat:DataService} needs {@code dct:title}, {@code dct:publisher} and
 * {@code dcat:endpointURL}, and explicitly <i>not</i> {@code dcat:servesDataset}. An interface
 * with no dataset is therefore a complete, valid catalog entry - which is what lets this ship
 * before categories exist (AP-UDP-11).
 */
final class DcatMapper {

	/** IANA media type IRIs: the portal wants an IRI, not a bare media type token. */
	private static final String IANA_MEDIA_TYPES = "http://www.iana.org/assignments/media-types/";

	/** Everything one sync run registers and links for one deployment. */
	record PublicationPlan(List<ServicePlan> services, List<DatasetPlan> datasets, List<String> problems) {

		boolean isEmpty() {
			return services.isEmpty() && datasets.isEmpty();
		}

		/** Every portal this plan touches, so the caller can resolve one client per portal. */
		Set<String> portals() {
			Set<String> portals = new LinkedHashSet<>();
			services.forEach(service -> portals.add(service.portal()));
			datasets.forEach(dataset -> portals.add(dataset.portal()));
			return portals;
		}
	}

	record ServicePlan(String portal, String catalog, String serviceId, dcat.DataService dcatService) {
	}

	record DatasetPlan(String portal, String catalog, String datasetId, dcat.Dataset dcatDataset,
			List<DistributionPlan> distributions, List<String> serviceIds) {
	}

	record DistributionPlan(String distributionId, String serviceId, dcat.Distribution dcatDistribution) {
	}

	private DcatMapper() {
	}

	/**
	 * Builds the registration plan of one deployment.
	 *
	 * @param deployment    the model, as it arrived in the registry
	 * @param publicBaseUrl the address the portal's consumers reach this runtime under - the host,
	 *                      without a mount prefix. Deployment configuration: the runtime behind a
	 *                      proxy cannot know it, which is why it is a component property and not a
	 *                      model attribute
	 */
	static PublicationPlan plan(EventAtlasDeployment deployment, String publicBaseUrl) {
		List<ServicePlan> services = new ArrayList<>();
		List<DatasetPlan> datasets = new ArrayList<>();
		List<String> problems = new ArrayList<>();
		if (deployment == null) {
			problems.add("No deployment given");
			return new PublicationPlan(services, datasets, problems);
		}

		Set<DcatPublication> ambiguous = ambiguousIdentifiers(deployment, problems);

		Map<String, NorthboundInterface> publishedInterfaces = new LinkedHashMap<>();
		for (NorthboundInterface iface : deployment.getInterfaces()) {
			String where = "Interface '" + iface.getId() + "'";
			if (iface.getPublication() == null) {
				continue; // not published: the opt-in gate, and it is silent on purpose
			}
			if (ambiguous.contains(iface.getPublication())) {
				continue; // already reported against the publication itself
			}
			int before = problems.size();
			ServicePlan planned = planInterface(iface, deployment.getHttp(), publicBaseUrl, where, problems);
			if (problems.size() == before) {
				services.add(planned);
				publishedInterfaces.put(iface.getId(), iface);
			}
		}

		for (PublishedDataset dataset : deployment.getDatasets()) {
			if (dataset.getPublication() == null) {
				continue;
			}
			if (ambiguous.contains(dataset.getPublication())) {
				continue;
			}
			String where = "Dataset '" + dataset.getId() + "'";
			int before = problems.size();
			DatasetPlan planned = planDataset(dataset, publishedInterfaces, deployment.getHttp(), publicBaseUrl,
					where, problems);
			if (problems.size() == before) {
				datasets.add(planned);
			}
		}
		rejectDuplicateIds(services, datasets, problems);
		return new PublicationPlan(services, datasets, problems);
	}

	/**
	 * Refuses a {@code DcatPublication} whose {@code identifier} override is reachable from more
	 * than one published element.
	 * <p>
	 * A publication is a <i>reusable</i> declaration in both this model and the data.atlas one:
	 * several elements may reference the same one, which is the whole point of the registry. The
	 * {@code identifier} attribute, though, renames exactly one entity in the portal. Shared, it
	 * would rename all of them to the same thing - two interfaces overwriting each other in
	 * {@code data-services}, or a dataset silently taking its interface's name.
	 * <p>
	 * The data.atlas twin never meets the first case, because its mapper plans one provider per
	 * call and cannot see two of them together. It avoids the second with an inheritance test
	 * ({@code publication == servicePublication}), which works there because a DataSet with no
	 * publication of its own inherits its DataService's. This model has no inheritance - a dataset
	 * either references a publication or is not published - so the test is not available, and the
	 * ambiguity is refused at its source instead.
	 * <p>
	 * Refused, not resolved: no rule says which element the override was meant for.
	 */
	private static Set<DcatPublication> ambiguousIdentifiers(EventAtlasDeployment deployment,
			List<String> problems) {
		Map<DcatPublication, Integer> referenceCount = new IdentityHashMap<>();
		deployment.getInterfaces().stream().map(NorthboundInterface::getPublication).filter(p -> p != null)
				.forEach(p -> referenceCount.merge(p, 1, Integer::sum));
		deployment.getDatasets().stream().map(PublishedDataset::getPublication).filter(p -> p != null)
				.forEach(p -> referenceCount.merge(p, 1, Integer::sum));

		Set<DcatPublication> ambiguous = Collections.newSetFromMap(new IdentityHashMap<>());
		referenceCount.forEach((publication, count) -> {
			if (count > 1 && blankToNull(publication.getIdentifier()) != null) {
				problems.add("Publication '" + publication.getId() + "' sets identifier '"
						+ publication.getIdentifier() + "' but is referenced by " + count
						+ " elements - an identifier renames one entity, so give each element its own "
						+ "publication or drop the override and let the element ids stand");
				ambiguous.add(publication);
			}
		});
		return ambiguous;
	}

	/**
	 * Drops every entity whose DCAT identifier is claimed twice within its collection.
	 * <p>
	 * {@link #ambiguousIdentifiers} removes the common cause. What is left is an override that
	 * collides with another element's plain id - publication A renaming its interface to
	 * {@code sta} while an interface actually called {@code sta} exists. All claimants are dropped
	 * rather than one picked, for the same reason.
	 */
	private static void rejectDuplicateIds(List<ServicePlan> services, List<DatasetPlan> datasets,
			List<String> problems) {
		Set<String> duplicateServices = duplicates(services.stream().map(ServicePlan::serviceId).toList());
		Set<String> duplicateDatasets = duplicates(datasets.stream().map(DatasetPlan::datasetId).toList());
		for (String id : duplicateServices) {
			problems.add("Data service identifier '" + id + "' is claimed by more than one interface - set a "
					+ "distinct DcatPublication.identifier, or let the element ids stand");
		}
		for (String id : duplicateDatasets) {
			problems.add("Dataset identifier '" + id + "' is claimed by more than one dataset - set a distinct "
					+ "DcatPublication.identifier, or let the element ids stand");
		}
		services.removeIf(service -> duplicateServices.contains(service.serviceId()));
		datasets.removeIf(dataset -> duplicateDatasets.contains(dataset.datasetId()));
	}

	private static Set<String> duplicates(List<String> ids) {
		Set<String> seen = new LinkedHashSet<>();
		Set<String> twice = new LinkedHashSet<>();
		ids.forEach(id -> {
			if (!seen.add(id)) {
				twice.add(id);
			}
		});
		return twice;
	}

	// --- interfaces ---------------------------------------------------------

	private static ServicePlan planInterface(NorthboundInterface iface, HttpEndpoint http, String publicBaseUrl,
			String where, List<String> problems) {
		DcatPublication publication = iface.getPublication();
		requireCatalog(publication, where, problems);

		String endpointUrl = endpointUrlOf(iface, http, publicBaseUrl, where, problems);
		dcat.DataService dcatService = DcatFactory.eINSTANCE.createDataService();
		if (endpointUrl != null) {
			dcatService.getEndpointURL().add(endpointUrl);
		}
		String endpointDescription = blankToNull(iface.getEndpointDescriptionUrl());
		if (endpointDescription != null) {
			dcatService.getEndpointDescription().add(endpointDescription);
		}
		DcatResourceMetadata.apply(dcatService, publication, iface.getName(), iface.getDescription(), where,
				problems);
		return new ServicePlan(publication.getPortal(), publication.getCatalog(),
				identifier(publication, iface.getId()), dcatService);
	}

	/**
	 * The {@code dcat:endpointURL} of an interface: the declared one, else derived from the public
	 * base URL, the HTTP section's mount and the path the kind is served at.
	 * <p>
	 * SensorThings over MQTT is never derivable - another protocol, another port, in practice
	 * another host - so it must declare its own. Saying so is better than inventing an address
	 * that answers nothing.
	 */
	private static String endpointUrlOf(NorthboundInterface iface, HttpEndpoint http, String publicBaseUrl,
			String where, List<String> problems) {
		String declared = blankToNull(iface.getEndpointUrl());
		if (declared != null) {
			if (!isAbsoluteIri(declared)) {
				problems.add(where + ": endpointUrl '" + declared + "' is not an absolute IRI - the portal "
						+ "refuses a bare token, a relative path or a value holding a space");
				return null;
			}
			return declared;
		}
		NorthboundInterfaceKind kind = iface.getKind();
		if (kind == NorthboundInterfaceKind.SENSORTHINGS_MQTT) {
			problems.add(where + ": a SENSORTHINGS_MQTT interface must declare its endpointUrl - its protocol, "
					+ "port and usually its host differ from the HTTP endpoint, so none can be derived");
			return null;
		}
		String base = blankToNull(publicBaseUrl);
		if (base == null) {
			problems.add(where + ": no public base URL is configured (set " + DcatPublicationConfigurator.PID
					+ "/public.base.url) and the interface declares no endpointUrl");
			return null;
		}
		if (!isAbsoluteIri(base)) {
			problems.add(where + ": the configured public base URL '" + base + "' is not an absolute IRI");
			return null;
		}
		if (http == null) {
			problems.add(where + ": the deployment declares no http section, so the mount path of a derived "
					+ "endpoint URL is unknown - declare endpointUrl instead");
			return null;
		}
		String path = join(blankToNull(http.getContextPath()), blankToNull(http.getRestPath()), pathOf(kind));
		return path.isEmpty() ? stripTrailingSlash(base) : stripTrailingSlash(base) + "/" + path;
	}

	/** Where a kind is served below the Jersey whiteboard. */
	private static String pathOf(NorthboundInterfaceKind kind) {
		return switch (kind) {
		case SENSORTHINGS_REST -> "v1.1";
		case NORTHBOUND_REST -> "sensinact";
		case SENSORTHINGS_MQTT -> "";
		};
	}

	/** The media type a kind serves, for the distributions of the datasets it serves. */
	private static String mediaTypeOf(NorthboundInterfaceKind kind) {
		return switch (kind) {
		case SENSORTHINGS_REST, NORTHBOUND_REST, SENSORTHINGS_MQTT -> "application/json";
		};
	}

	// --- datasets -----------------------------------------------------------

	private static DatasetPlan planDataset(PublishedDataset dataset, Map<String, NorthboundInterface> published,
			HttpEndpoint http, String publicBaseUrl, String where, List<String> problems) {
		DcatPublication publication = dataset.getPublication();
		requireCatalog(publication, where, problems);

		dcat.Dataset dcatDataset = DcatFactory.eINSTANCE.createDataset();
		DcatResourceMetadata.apply(dcatDataset, publication, dataset.getName(), dataset.getDescription(), where,
				problems);
		String language = language(publication);
		publication.getKeywords().forEach(keyword -> dcatDataset.getKeyword().add(literal(keyword, language)));
		publication.getThemes().forEach(theme -> dcatDataset.getTheme().add(theme));

		List<NorthboundInterface> servedBy = new ArrayList<>();
		for (NorthboundInterface iface : dataset.getServedBy()) {
			if (!published.containsKey(iface.getId())) {
				problems.add(where + ": it is served by interface '" + iface.getId()
						+ "', which is not being published - it declares no publication, or its own "
						+ "declaration was refused. An unpublished interface cannot carry a distribution");
				continue;
			}
			if (!samePortal(publication, iface.getPublication())) {
				problems.add(where + ": its publication names portal '" + portalOf(publication)
						+ "' but interface '" + iface.getId() + "' publishes to '"
						+ portalOf(iface.getPublication()) + "' - a dataset cannot leave its service's portal");
				continue;
			}
			servedBy.add(iface);
		}
		if (servedBy.isEmpty()) {
			problems.add(where + ": no published interface serves it, so it would have no distribution");
		}

		String datasetId = identifier(publication, dataset.getId());
		List<DistributionPlan> distributions = new ArrayList<>();
		List<String> serviceIds = new ArrayList<>();
		for (NorthboundInterface iface : servedBy) {
			String serviceId = identifier(iface.getPublication(), iface.getId());
			serviceIds.add(serviceId);
			String accessUrl = accessUrl(iface, dataset, http, publicBaseUrl, where, problems);
			distributions.add(planDistribution(datasetId + "-" + iface.getId(), serviceId,
					mediaTypeOf(iface.getKind()), accessUrl, publication, where, problems));
		}
		return new DatasetPlan(publication.getPortal(), publication.getCatalog(), datasetId, dcatDataset,
				distributions, serviceIds);
	}

	private static String accessUrl(NorthboundInterface iface, PublishedDataset dataset, HttpEndpoint http,
			String publicBaseUrl, String where, List<String> problems) {
		String endpointUrl = endpointUrlOf(iface, http, publicBaseUrl, where, problems);
		if (endpointUrl == null) {
			return null;
		}
		String accessPath = blankToNull(dataset.getAccessPath());
		return accessPath == null ? endpointUrl
				: stripTrailingSlash(endpointUrl) + "/" + stripLeadingSlash(accessPath);
	}

	private static DistributionPlan planDistribution(String distributionId, String serviceId, String mediaType,
			String accessUrl, DcatPublication publication, String where, List<String> problems) {
		dcat.Distribution distribution = DcatFactory.eINSTANCE.createDistribution();
		String language = language(publication);
		distribution.setTitle(literal(mediaType, language));
		distribution.setDescription(literal("Served as " + mediaType, language));
		if (accessUrl != null) {
			distribution.getAccessURL().add(accessUrl);
		}
		distribution.setMediaType(IANA_MEDIA_TYPES + mediaType);

		String licenseUri = blankToNull(publication.getLicenseUri());
		if (licenseUri == null) {
			problems.add(where + ": its distributions need a license, and publication '" + publication.getId()
					+ "' declares no licenseUri");
		} else {
			LicenseDocument license = TermsFactory.eINSTANCE.createLicenseDocument();
			license.setAbout(licenseUri);
			distribution.setLicense(license);
		}
		return new DistributionPlan(distributionId, serviceId, distribution);
	}

	// --- helpers ------------------------------------------------------------

	private static void requireCatalog(DcatPublication publication, String where, List<String> problems) {
		if (blankToNull(publication.getCatalog()) == null) {
			problems.add(where + ": publication '" + publication.getId() + "' names no target catalog");
		}
	}

	private static boolean samePortal(DcatPublication one, DcatPublication other) {
		return portalOf(one).equals(portalOf(other));
	}

	private static String portalOf(DcatPublication publication) {
		String portal = publication == null ? null : blankToNull(publication.getPortal());
		return portal == null ? "" : portal;
	}

	/**
	 * Whether a value can serve as an IRI-valued DCAT property. The portal enforces this itself
	 * and answers a violation with a model-constraint refusal; catching it here names the
	 * attribute to fix instead.
	 */
	private static boolean isAbsoluteIri(String value) {
		int scheme = value.indexOf("://");
		return scheme > 0 && value.indexOf(' ') < 0 && value.length() > scheme + 3;
	}

	private static String join(String... segments) {
		StringBuilder joined = new StringBuilder();
		for (String segment : segments) {
			String clean = segment == null ? "" : stripTrailingSlash(stripLeadingSlash(segment));
			if (clean.isEmpty()) {
				continue;
			}
			if (joined.length() > 0) {
				joined.append('/');
			}
			joined.append(clean);
		}
		return joined.toString();
	}

	private static String stripTrailingSlash(String value) {
		String stripped = value;
		while (stripped.endsWith("/")) {
			stripped = stripped.substring(0, stripped.length() - 1);
		}
		return stripped;
	}

	private static String stripLeadingSlash(String value) {
		String stripped = value;
		while (stripped.startsWith("/")) {
			stripped = stripped.substring(1);
		}
		return stripped;
	}
}
