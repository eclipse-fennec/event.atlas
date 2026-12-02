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
package org.eclipse.fennec.event.atlas.deployment.impl;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.fennec.event.atlas.deployment.ConfigurationRecord;
import org.eclipse.fennec.event.atlas.deployment.DeploymentPlan;
import org.eclipse.fennec.event.atlas.model.deployment.DcatPublication;
import org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage;
import org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment;
import org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind;
import org.junit.jupiter.api.Test;

/**
 * Loads the shipped example models. They are documentation, and documentation that no longer
 * parses is worse than none - so the build reads them the way a runtime would.
 */
class ExampleDeploymentTest {

	@Test
	void theDockerExampleLoadsAndPlansWithoutProblems() throws IOException {
		EventAtlasDeployment deployment = load("deployment-docker.xmi");

		assertThat(deployment.getDeploymentId()).isEqualTo("eventatlas-docker");
		DeploymentPlan plan = DeploymentPlanner.plan(deployment);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.records().stream().map(ConfigurationRecord::pid)).contains("org.apache.felix.http~eventHttp",
				"AtlasEObjectProvider~atlas", "sensinact.southbound.mqtt~eventatlas-broker",
				"event.atlas.southbound.mqtt~eventatlas-mqtt-json", "event.atlas.southbound.rest",
				"event.atlas.southbound.ingest", "sensinact.history.timescale",
				"sensinact.history.filter~slow-drift", "sensinact.history.housekeeping~cleanup");
	}

	@Test
	void durationsInTheExampleAreIsoLiteralsThatParse() throws IOException {
		EventAtlasDeployment deployment = load("deployment-docker.xmi");

		HistorizationFilter filter = deployment.getHistory().getFilters().get(0);
		assertThat(filter.getChangeMaxInterval()).isEqualTo("PT15M");
		assertThat(Duration.parse(filter.getChangeMaxInterval())).isEqualTo(Duration.ofMinutes(15));
		String retentionPeriod = deployment.getHistory().getHousekeeping().get(0).getRetentionPeriod();
		assertThat(retentionPeriod).isEqualTo("P90D");
		assertThat(Duration.parse(retentionPeriod)).isEqualTo(Duration.ofDays(90));
	}

	@Test
	void theHistoryTuningExampleClaimsOnlyTheNewFactoryPids() throws IOException {
		DeploymentPlan plan = DeploymentPlanner.plan(load("deployment-history-tuning.xmi"));

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.records().stream().map(ConfigurationRecord::pid))
				.containsExactlyInAnyOrder("sensinact.history.filter~temperature-deadband",
						"sensinact.history.filter~changes-only", "sensinact.history.housekeeping~ninety-days");
	}

	/**
	 * The publication example writes nothing. That is the whole point of it: the publication
	 * sections are read by the omittable DCAT bundle, so dropping this file into a runtime that
	 * does not carry that bundle changes no configuration at all - it is inert, not broken.
	 */
	@Test
	void theDcatPublicationExampleClaimsNoConfiguration() throws IOException {
		EventAtlasDeployment deployment = load("deployment-dcat-publication.xmi");

		assertThat(deployment.getDeploymentId()).isEqualTo("eventatlas-dcat-publication");
		DeploymentPlan plan = DeploymentPlanner.plan(deployment);

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.records()).isEmpty();
	}

	/**
	 * Every publication reference in the example resolves. An unresolved one is an EMF proxy whose
	 * attributes all read null, which the mapper would report as a publication without a publisher
	 * - a confusing way to learn that an id was misspelled.
	 */
	@Test
	void theDcatPublicationExampleWiresItsReferences() throws IOException {
		EventAtlasDeployment deployment = load("deployment-dcat-publication.xmi");

		assertThat(deployment.getPublications()).singleElement()
				.satisfies(publication -> assertThat(publication.getId()).isEqualTo("open-data"));
		DcatPublication publication = deployment.getPublications().get(0);

		assertThat(deployment.getInterfaces()).hasSize(2)
				.allSatisfy(iface -> assertThat(iface.getPublication()).isSameAs(publication));
		assertThat(deployment.getInterfaces()).extracting(NorthboundInterface::getKind)
				.containsExactly(NorthboundInterfaceKind.SENSORTHINGS_REST,
						NorthboundInterfaceKind.SENSORTHINGS_MQTT);

		assertThat(deployment.getDatasets()).singleElement().satisfies(dataset -> {
			assertThat(dataset.getPublication()).isSameAs(publication);
			assertThat(dataset.getServedBy()).containsExactlyElementsOf(deployment.getInterfaces());
		});
	}

	private static EventAtlasDeployment load(String fileName) throws IOException {
		Path file = Path.of("model", "examples", fileName);
		assertThat(Files.isRegularFile(file)).as("example %s exists", file).isTrue();

		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi",
				new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(DeploymentPackage.eNS_URI, DeploymentPackage.eINSTANCE);
		EPackage.Registry.INSTANCE.put(DeploymentPackage.eNS_URI, DeploymentPackage.eINSTANCE);

		Resource resource = resourceSet.createResource(URI.createFileURI(file.toAbsolutePath().toString()));
		resource.load(null);
		assertThat(resource.getErrors()).isEmpty();
		return (EventAtlasDeployment) resource.getContents().get(0);
	}
}
