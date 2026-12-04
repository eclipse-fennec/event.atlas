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

import static org.assertj.core.api.Assertions.assertThat;

import org.eclipse.fennec.atlas.configuration.DcatPublication;
import org.eclipse.fennec.event.atlas.model.deployment.DeploymentFactory;
import org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment;
import org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind;
import org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.DatasetPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.PublicationPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.ServicePlan;
import org.junit.jupiter.api.Test;

class DcatMapperTest {

	private static final DeploymentFactory FACTORY = DeploymentFactory.eINSTANCE;
	private static final String BASE = "https://sensors.example.org";

	// --- the opt-in gate ----------------------------------------------------

	@Test
	void emptyDeploymentPublishesNothing() {
		PublicationPlan plan = DcatMapper.plan(deployment(), BASE);

		assertThat(plan.services()).isEmpty();
		assertThat(plan.datasets()).isEmpty();
		assertThat(plan.problems()).isEmpty();
	}

	@Test
	void missingDeploymentIsReportedRatherThanThrown() {
		PublicationPlan plan = DcatMapper.plan(null, BASE);

		assertThat(plan.isEmpty()).isTrue();
		assertThat(plan.problems()).hasSize(1);
	}

	@Test
	void anInterfaceWithoutAPublicationIsSilentlySkipped() {
		EventAtlasDeployment deployment = deployment();
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, null));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services()).isEmpty();
		assertThat(plan.problems()).isEmpty();
	}

	// --- data services ------------------------------------------------------

	@Test
	void aPublishedInterfaceBecomesADataServiceWithNoDatasetNeeded() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.datasets()).isEmpty();
		assertThat(plan.services()).singleElement().satisfies(service -> {
			assertThat(service.serviceId()).isEqualTo("sta");
			assertThat(service.catalog()).isEqualTo("jena");
			assertThat(service.dcatService().getEndpointURL())
					.containsExactly("https://sensors.example.org/event/rest/v1.1");
			assertThat(service.dcatService().getTitle().get(0).getValue()).isEqualTo("SensorThings");
			assertThat(service.dcatService().getPublisher().getName().get(0).getValue()).isEqualTo("Stadt Jena");
		});
	}

	@Test
	void northboundRestIsServedUnderItsOwnPath() {
		EventAtlasDeployment deployment = deployment();
		deployment.getInterfaces()
				.add(iface("rest", NorthboundInterfaceKind.NORTHBOUND_REST, publication(deployment)));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services().get(0).dcatService().getEndpointURL())
				.containsExactly("https://sensors.example.org/event/rest/sensinact");
	}

	@Test
	void aDeclaredEndpointUrlWinsOverTheDerivedOne() {
		EventAtlasDeployment deployment = deployment();
		NorthboundInterface iface = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST,
				publication(deployment));
		iface.setEndpointUrl("https://proxy.example.org/sta/v1.1");
		deployment.getInterfaces().add(iface);

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services().get(0).dcatService().getEndpointURL())
				.containsExactly("https://proxy.example.org/sta/v1.1");
	}

	@Test
	void mqttMustDeclareItsOwnEndpointUrlBecauseNoneCanBeDerived() {
		EventAtlasDeployment deployment = deployment();
		deployment.getInterfaces()
				.add(iface("mqtt", NorthboundInterfaceKind.SENSORTHINGS_MQTT, publication(deployment)));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services()).isEmpty();
		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("must declare its endpointUrl");
	}

	@Test
	void aDeclaredMqttEndpointUrlIsAccepted() {
		EventAtlasDeployment deployment = deployment();
		NorthboundInterface mqtt = iface("mqtt", NorthboundInterfaceKind.SENSORTHINGS_MQTT,
				publication(deployment));
		mqtt.setEndpointUrl("mqtt://sensors.example.org:1883");
		deployment.getInterfaces().add(mqtt);

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.services().get(0).dcatService().getEndpointURL())
				.containsExactly("mqtt://sensors.example.org:1883");
	}

	@Test
	void aNonIriEndpointUrlIsRefusedHereRatherThanByThePortal() {
		EventAtlasDeployment deployment = deployment();
		NorthboundInterface iface = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST,
				publication(deployment));
		iface.setEndpointUrl("/event/rest/v1.1");
		deployment.getInterfaces().add(iface);

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services()).isEmpty();
		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("not an absolute IRI");
	}

	@Test
	void aMissingPublicBaseUrlIsRefusedWithTheSettingToFix() {
		EventAtlasDeployment deployment = deployment();
		deployment.getInterfaces()
				.add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication(deployment)));

		PublicationPlan plan = DcatMapper.plan(deployment, "");

		assertThat(plan.services()).isEmpty();
		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("public.base.url");
	}

	@Test
	void oneBadInterfaceDoesNotStopTheOthers() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		deployment.getInterfaces()
				.add(iface("mqtt", NorthboundInterfaceKind.SENSORTHINGS_MQTT, publication));
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).hasSize(1);
		assertThat(plan.services()).extracting(ServicePlan::serviceId).containsExactly("sta");
	}

	// --- metadata rules -----------------------------------------------------

	@Test
	void anExplicitTitleWinsOverTheInterfaceName() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setTitle("Jena Open Sensor API");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services().get(0).dcatService().getTitle().get(0).getValue())
				.isEqualTo("Jena Open Sensor API");
	}

	@Test
	void aMissingPublisherIsDiagnosedRatherThanLeftToThePortal() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setPublisherName(null);
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("publisherName");
	}

	@Test
	void aPlainContactEmailBecomesAMailtoIri() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setContactEmail("opendata@jena.de");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services().get(0).dcatService().getContactPoint().get(0).getHasEmail())
				.containsExactly("mailto:opendata@jena.de");
	}

	@Test
	void anIdentifierOverrideReplacesTheElementId() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setIdentifier("jena-sta");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services().get(0).serviceId()).isEqualTo("jena-sta");
	}

	// --- datasets and their distributions -----------------------------------

	@Test
	void aDatasetGetsOneDistributionPerServingInterface() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		NorthboundInterface sta = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication);
		NorthboundInterface rest = iface("rest", NorthboundInterfaceKind.NORTHBOUND_REST, publication);
		deployment.getInterfaces().add(sta);
		deployment.getInterfaces().add(rest);
		deployment.getDatasets().add(dataset("all", publication, sta, rest));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.datasets()).singleElement().satisfies(dataset -> {
			assertThat(dataset.serviceIds()).containsExactly("sta", "rest");
			assertThat(dataset.distributions()).hasSize(2);
			assertThat(dataset.distributions().get(0).distributionId()).isEqualTo("all-sta");
			assertThat(dataset.distributions().get(0).dcatDistribution().getAccessURL())
					.containsExactly("https://sensors.example.org/event/rest/v1.1");
			assertThat(dataset.distributions().get(0).dcatDistribution().getLicense().getAbout())
					.isEqualTo("https://example.org/dl-by-de");
		});
	}

	@Test
	void anAccessPathIsAppendedToEveryServingInterface() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		NorthboundInterface sta = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication);
		deployment.getInterfaces().add(sta);
		PublishedDataset dataset = dataset("buildings", publication, sta);
		dataset.setAccessPath("/Things");
		deployment.getDatasets().add(dataset);

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.datasets().get(0).distributions().get(0).dcatDistribution().getAccessURL())
				.containsExactly("https://sensors.example.org/event/rest/v1.1/Things");
	}

	@Test
	void aDatasetServedByNoPublishedInterfaceIsRefused() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		NorthboundInterface unpublished = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, null);
		deployment.getInterfaces().add(unpublished);
		deployment.getDatasets().add(dataset("all", publication, unpublished));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.datasets()).isEmpty();
		assertThat(plan.problems()).anySatisfy(problem -> assertThat(problem).contains("is not being published"));
	}

	@Test
	void aDatasetCannotLeaveItsServiceSPortal() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication servicePublication = publication(deployment);
		servicePublication.setPortal("city");
		DcatPublication datasetPublication = publication(deployment);
		datasetPublication.setId("other");
		datasetPublication.setPortal("internal");
		NorthboundInterface sta = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, servicePublication);
		deployment.getInterfaces().add(sta);
		deployment.getDatasets().add(dataset("all", datasetPublication, sta));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.datasets()).isEmpty();
		assertThat(plan.problems()).anySatisfy(problem -> assertThat(problem).contains("cannot leave"));
	}

	@Test
	void aMissingLicenceIsDiagnosedBecauseADistributionNeedsOne() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setLicenseUri(null);
		NorthboundInterface sta = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication);
		deployment.getInterfaces().add(sta);
		deployment.getDatasets().add(dataset("all", publication, sta));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.datasets()).isEmpty();
		assertThat(plan.problems()).anySatisfy(problem -> assertThat(problem).contains("licenseUri"));
	}

	@Test
	void keywordsAndThemesReachTheDatasetOnly() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.getKeywords().add("Sensorik");
		publication.getThemes().add("http://publications.europa.eu/resource/authority/data-theme/ENVI");
		NorthboundInterface sta = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication);
		deployment.getInterfaces().add(sta);
		deployment.getDatasets().add(dataset("all", publication, sta));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		DatasetPlan dataset = plan.datasets().get(0);
		assertThat(dataset.dcatDataset().getKeyword().get(0).getValue()).isEqualTo("Sensorik");
		assertThat(dataset.dcatDataset().getTheme()).hasSize(1);
	}

	@Test
	void everyPortalThePlanTouchesIsReported() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setPortal("city");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.portals()).containsExactly("city");
	}

	@Test
	void anIdentifierOverrideOnASharedPublicationIsRefusedAtItsSource() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setIdentifier("jena-api");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));
		deployment.getInterfaces().add(iface("rest", NorthboundInterfaceKind.NORTHBOUND_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services()).isEmpty();
		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("is referenced by 2 elements");
	}

	@Test
	void aDatasetDoesNotInheritTheIdentifierOfTheInterfaceItSharesAPublicationWith() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		publication.setIdentifier("jena-sta");
		NorthboundInterface sta = iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication);
		deployment.getInterfaces().add(sta);
		deployment.getDatasets().add(dataset("all", publication, sta));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		// Without the guard the dataset would have been renamed "jena-sta" too, in a different
		// collection, so no duplicate check would ever have seen it.
		assertThat(plan.services()).isEmpty();
		assertThat(plan.datasets()).isEmpty();
		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("an identifier renames one entity");
	}

	@Test
	void anIdentifierOverrideOnAPublicationUsedOnceStillApplies() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication shared = publication(deployment);
		DcatPublication own = publication(deployment);
		own.setId("sta-only");
		own.setIdentifier("jena-sta");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, own));
		deployment.getInterfaces().add(iface("rest", NorthboundInterfaceKind.NORTHBOUND_REST, shared));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.services()).extracting(ServicePlan::serviceId).containsExactly("jena-sta", "rest");
	}

	@Test
	void anOverrideThatCollidesWithAnotherElementSPlainIdDropsBoth() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication plain = publication(deployment);
		DcatPublication renaming = publication(deployment);
		renaming.setId("renaming");
		renaming.setIdentifier("sta");
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, plain));
		deployment.getInterfaces().add(iface("rest", NorthboundInterfaceKind.NORTHBOUND_REST, renaming));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.services()).isEmpty();
		assertThat(plan.problems()).singleElement(org.assertj.core.api.InstanceOfAssertFactories.STRING)
				.contains("claimed by more than one interface");
	}

	@Test
	void distinctElementIdsNeedNoOverrideAndDoNotCollide() {
		EventAtlasDeployment deployment = deployment();
		DcatPublication publication = publication(deployment);
		deployment.getInterfaces().add(iface("sta", NorthboundInterfaceKind.SENSORTHINGS_REST, publication));
		deployment.getInterfaces().add(iface("rest", NorthboundInterfaceKind.NORTHBOUND_REST, publication));

		PublicationPlan plan = DcatMapper.plan(deployment, BASE);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.services()).extracting(ServicePlan::serviceId).containsExactly("sta", "rest");
	}

	// --- fixtures -----------------------------------------------------------

	private static EventAtlasDeployment deployment() {
		EventAtlasDeployment deployment = FACTORY.createEventAtlasDeployment();
		deployment.setDeploymentId("jena");
		HttpEndpoint http = FACTORY.createHttpEndpoint();
		http.setContextPath("event/");
		http.setRestPath("rest");
		http.setWhiteboardName("eventrest");
		deployment.setHttp(http);
		return deployment;
	}

	private static DcatPublication publication(EventAtlasDeployment deployment) {
		DcatPublication publication = org.eclipse.fennec.atlas.configuration.AtlasConfigFactory.eINSTANCE.createDcatPublication();
		publication.setId("open-data");
		publication.setCatalog("jena");
		publication.setPublisherName("Stadt Jena");
		publication.setLicenseUri("https://example.org/dl-by-de");
		deployment.getPublications().add(publication);
		return publication;
	}

	private static NorthboundInterface iface(String id, NorthboundInterfaceKind kind,
			DcatPublication publication) {
		NorthboundInterface iface = FACTORY.createNorthboundInterface();
		iface.setId(id);
		iface.setKind(kind);
		iface.setName("SensorThings");
		iface.setDescription("Sensor readings of the city.");
		iface.setPublication(publication);
		return iface;
	}

	private static PublishedDataset dataset(String id, DcatPublication publication,
			NorthboundInterface... servedBy) {
		PublishedDataset dataset = FACTORY.createPublishedDataset();
		dataset.setId(id);
		dataset.setName("Sensordaten");
		dataset.setDescription("Alle Sensoren.");
		dataset.setPublication(publication);
		for (NorthboundInterface iface : servedBy) {
			dataset.getServedBy().add(iface);
		}
		return dataset;
	}
}
