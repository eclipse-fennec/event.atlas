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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage;
import org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.DatasetPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.PublicationPlan;
import org.eclipse.fennec.event.atlas.publication.dcat.DcatMapper.ServicePlan;
import org.junit.jupiter.api.Test;

/**
 * Plans the shipped example model the way a runtime would.
 * <p>
 * The example is documentation, and a declaration the mapper refuses is documentation that
 * teaches the wrong thing - the refusal would reach a reader only as a warning line in a log they
 * do not have yet.
 */
class ExamplePublicationTest {

	private static final Path EXAMPLE = Path.of("..", "org.eclipse.fennec.event.atlas.deployment", "model",
			"examples", "deployment-dcat-publication.xmi");

	/**
	 * With no public base URL at all. Every interface in the example declares its own endpoint
	 * URL, which is what lets the example be dropped into a runtime that has never set
	 * EVENTATLAS_PUBLIC_BASE_URL.
	 */
	@Test
	void theExamplePlansWithoutAPublicBaseUrl() throws IOException {
		PublicationPlan plan = DcatMapper.plan(loadExample(), "");

		assertThat(plan.problems()).isEmpty();
		assertThat(plan.portals()).containsExactly("portal");

		assertThat(plan.services()).hasSize(2);
		assertThat(plan.services()).extracting(ServicePlan::serviceId)
				.containsExactly("sensorthings-rest", "sensorthings-mqtt");
		assertThat(plan.services()).extracting(ServicePlan::catalog).containsOnly("city-catalog");
		assertThat(plan.services().get(0).dcatService().getEndpointURL())
				.containsExactly("https://sensors.example.city/event/rest/v1.1");
		assertThat(plan.services().get(1).dcatService().getEndpointURL())
				.containsExactly("mqtt://sensors.example.city:1883");
	}

	/** One dataset, one distribution per serving interface, each pointing back at its service. */
	@Test
	void theExampleDatasetIsServedByBothInterfaces() throws IOException {
		PublicationPlan plan = DcatMapper.plan(loadExample(), "");

		assertThat(plan.datasets()).singleElement().satisfies(dataset -> {
			assertThat(dataset.datasetId()).isEqualTo("city-sensors");
			assertThat(dataset.serviceIds()).containsExactly("sensorthings-rest", "sensorthings-mqtt");
			assertThat(dataset.distributions()).extracting(DcatMapper.DistributionPlan::serviceId)
					.containsExactly("sensorthings-rest", "sensorthings-mqtt");
		});
	}

	/** The two values the portal's shapes refuse a publication without. */
	@Test
	void theExampleCarriesAPublisherAndALicense() throws IOException {
		PublicationPlan plan = DcatMapper.plan(loadExample(), "");

		assertThat(plan.services().get(0).dcatService().getPublisher().getName().get(0).getValue())
				.isEqualTo("City of Example");
		DatasetPlan dataset = plan.datasets().get(0);
		assertThat(dataset.distributions().get(0).dcatDistribution().getLicense()).isNotNull();
	}

	private static EventAtlasDeployment loadExample() throws IOException {
		assertThat(Files.isRegularFile(EXAMPLE)).as("example %s exists", EXAMPLE).isTrue();

		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi",
				new XMIResourceFactoryImpl());
		resourceSet.getPackageRegistry().put(DeploymentPackage.eNS_URI, DeploymentPackage.eINSTANCE);
		EPackage.Registry.INSTANCE.put(DeploymentPackage.eNS_URI, DeploymentPackage.eINSTANCE);

		Resource resource = resourceSet
				.createResource(URI.createFileURI(EXAMPLE.toAbsolutePath().toString()));
		resource.load(null);
		assertThat(resource.getErrors()).isEmpty();
		return (EventAtlasDeployment) resource.getContents().get(0);
	}
}
