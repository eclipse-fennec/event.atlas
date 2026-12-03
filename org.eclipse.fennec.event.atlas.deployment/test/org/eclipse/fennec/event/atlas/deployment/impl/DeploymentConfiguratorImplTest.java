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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import org.eclipse.fennec.event.atlas.deployment.PublicationHandler;
import org.eclipse.fennec.atlas.configuration.DcatPublication;
import org.eclipse.fennec.event.atlas.model.deployment.DeploymentFactory;
import org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment;
import org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter;
import org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.osgi.service.cm.Configuration;
import org.osgi.service.cm.ConfigurationAdmin;

/**
 * Covers the parts that can damage a running runtime: the ownership guard, the deletion of PIDs a
 * shrunken model no longer asks for, and the read-back that makes that deletion survive a restart.
 */
class DeploymentConfiguratorImplTest {

	private static final DeploymentFactory FACTORY = DeploymentFactory.eINSTANCE;
	private static final String FILTER_PID = "sensinact.history.filter~drift";

	private ConfigurationAdmin configurationAdmin;
	private DeploymentConfiguratorImpl configurator;
	private final Map<String, Configuration> configurations = new HashMap<>();

	private final List<LogRecord> logged = new ArrayList<>();
	private Handler logCapture;

	@BeforeEach
	void setUp() throws Exception {
		configurationAdmin = mock(ConfigurationAdmin.class);
		configurator = new DeploymentConfiguratorImpl();
		configurator.configurationAdmin = configurationAdmin;
		when(configurationAdmin.listConfigurations(anyString())).thenReturn(null);

		// The publication diagnosis has exactly one observable effect - a log line - so the test
		// reads the log rather than pretending there is something else to assert.
		logCapture = new Handler() {
			@Override
			public void publish(LogRecord record) {
				logged.add(record);
			}

			@Override
			public void flush() {
			}

			@Override
			public void close() {
			}
		};
		logCapture.setLevel(Level.ALL);
		configuratorLogger().addHandler(logCapture);
	}

	@AfterEach
	void tearDown() {
		configuratorLogger().removeHandler(logCapture);
	}

	private static Logger configuratorLogger() {
		return Logger.getLogger(DeploymentConfiguratorImpl.class.getName());
	}

	private List<String> warnings() {
		return logged.stream().filter(record -> record.getLevel().intValue() >= Level.WARNING.intValue())
				.map(LogRecord::getMessage).toList();
	}

	@Test
	void aFreshPidIsCreatedAndStampedWithItsOwner() throws Exception {
		Configuration created = emptyConfiguration(FILTER_PID);

		configurator.apply("eventatlas", deploymentWithFilter("drift"));

		Dictionary<String, Object> written = captureUpdate(created);
		assertThat(written.get(DeploymentConfiguratorImpl.OWNER_PROPERTY)).isEqualTo("eventatlas");
		assertThat(written.get("name")).isEqualTo("drift");
	}

	@Test
	void anExistingPidWithNoOwnerStampIsLeftAlone() throws Exception {
		Configuration foreign = configurationWith(FILTER_PID, properties(Map.of("name", "from-json")));

		configurator.apply("eventatlas", deploymentWithFilter("drift"));

		verify(foreign, never()).update(any());
	}

	@Test
	void aPidOwnedByAnotherDeploymentIsLeftAlone() throws Exception {
		Configuration otherDeployments = configurationWith(FILTER_PID,
				properties(Map.of(DeploymentConfiguratorImpl.OWNER_PROPERTY, "somebody-else")));

		configurator.apply("eventatlas", deploymentWithFilter("drift"));

		verify(otherDeployments, never()).update(any());
	}

	@Test
	void aPidTheModelNoLongerAsksForIsDeleted() throws Exception {
		Configuration first = emptyConfiguration(FILTER_PID);
		configurator.apply("eventatlas", deploymentWithFilter("drift"));

		Configuration second = emptyConfiguration("sensinact.history.filter~renamed");
		stampAsOwnedBy(first, "eventatlas");
		listConfigurationsReturns(first);

		configurator.apply("eventatlas", deploymentWithFilter("renamed"));

		verify(first).delete();
		verify(second).update(any());
	}

	@Test
	void configurationsWrittenBeforeARestartAreAdoptedSoTheyCanStillBeDeleted() throws Exception {
		// A fresh instance, as after a restart: nothing in memory, but ConfigAdmin has kept the
		// stamped configuration a previous run wrote.
		Configuration survivor = configurationWith(FILTER_PID,
				properties(Map.of(DeploymentConfiguratorImpl.OWNER_PROPERTY, "eventatlas")));
		listConfigurationsReturns(survivor);
		emptyConfiguration("sensinact.history.filter~renamed");

		configurator.apply("eventatlas", deploymentWithFilter("renamed"));

		verify(survivor).delete();
	}

	@Test
	void retractDeletesEverythingTheDeploymentWrote() throws Exception {
		Configuration owned = configurationWith(FILTER_PID,
				properties(Map.of(DeploymentConfiguratorImpl.OWNER_PROPERTY, "eventatlas")));
		listConfigurationsReturns(owned);

		configurator.retract("eventatlas");

		verify(owned).delete();
	}

	@Test
	void filterValuesAreEscapedSoAWildcardCannotWiden() {
		assertThat(DeploymentConfiguratorImpl.escapeFilterValue("a*b")).isEqualTo("a\\*b");
		assertThat(DeploymentConfiguratorImpl.escapeFilterValue("a)b")).isEqualTo("a\\)b");
		assertThat(DeploymentConfiguratorImpl.escapeFilterValue("plain")).isEqualTo("plain");
	}

	// --- the publication diagnosis (configuration-policy=require makes silence the default) ---

	@Test
	void aDeclaredPublicationWithNoHandlerPresentIsWarnedAbout() throws Exception {
		configurator.apply("eventatlas", deploymentWithPublication());

		assertThat(warnings()).anySatisfy(warning -> assertThat(warning)
				.contains("declares a publication, but no publication handler is present"));
	}

	@Test
	void theWarningNamesTheHandlerBundleAndWhereToLook() throws Exception {
		configurator.apply("eventatlas", deploymentWithPublication());

		assertThat(warnings()).anySatisfy(warning -> assertThat(warning)
				.contains("org.eclipse.fennec.event.atlas.publication.dcat").contains("scr:list"));
	}

	@Test
	void aBoundHandlerSilencesTheWarning() throws Exception {
		configurator.addPublicationHandler(() -> "dcat");

		configurator.apply("eventatlas", deploymentWithPublication());

		assertThat(warnings()).noneSatisfy(warning -> assertThat(warning).contains("publication handler"));
	}

	@Test
	void aHandlerThatLeavesBringsTheWarningBack() throws Exception {
		PublicationHandler handler = () -> "dcat";
		configurator.addPublicationHandler(handler);
		configurator.removePublicationHandler(handler);

		configurator.apply("eventatlas", deploymentWithPublication());

		assertThat(warnings()).anySatisfy(warning -> assertThat(warning)
				.contains("no publication handler is present"));
	}

	@Test
	void anInterfaceThatOptsOutOfPublicationIsNotWarnedAbout() throws Exception {
		EventAtlasDeployment deployment = deploymentWithPublication();
		deployment.getInterfaces().get(0).setPublication(null);

		configurator.apply("eventatlas", deployment);

		assertThat(warnings()).noneSatisfy(warning -> assertThat(warning).contains("publication handler"));
	}

	/** A deployment whose interface opts in to publication - the trigger for the diagnosis. */
	private EventAtlasDeployment deploymentWithPublication() {
		EventAtlasDeployment deployment = FACTORY.createEventAtlasDeployment();
		deployment.setDeploymentId("eventatlas");
		DcatPublication publication = org.eclipse.fennec.atlas.configuration.AtlasConfigFactory.eINSTANCE.createDcatPublication();
		publication.setId("open-data");
		publication.setCatalog("jena");
		deployment.getPublications().add(publication);
		NorthboundInterface iface = FACTORY.createNorthboundInterface();
		iface.setId("sta");
		iface.setKind(NorthboundInterfaceKind.SENSORTHINGS_REST);
		iface.setPublication(publication);
		deployment.getInterfaces().add(iface);
		return deployment;
	}

	private EventAtlasDeployment deploymentWithFilter(String filterName) {
		EventAtlasDeployment deployment = FACTORY.createEventAtlasDeployment();
		deployment.setDeploymentId("eventatlas");
		HistoryConfig history = FACTORY.createHistoryConfig();
		HistorizationFilter filter = FACTORY.createHistorizationFilter();
		filter.setName(filterName);
		history.getFilters().add(filter);
		deployment.setHistory(history);
		return deployment;
	}

	/** A PID ConfigAdmin does not have yet: {@code getProperties()} is null. */
	private Configuration emptyConfiguration(String pid) throws IOException {
		return configurationWith(pid, null);
	}

	private Configuration configurationWith(String pid, Dictionary<String, Object> existing) throws IOException {
		Configuration configuration = mock(Configuration.class);
		when(configuration.getPid()).thenReturn(pid);
		when(configuration.getProperties()).thenReturn(existing);
		configurations.put(pid, configuration);
		int separator = pid.indexOf('~');
		if (separator > 0) {
			when(configurationAdmin.getFactoryConfiguration(eq(pid.substring(0, separator)),
					eq(pid.substring(separator + 1)), anyString())).thenReturn(configuration);
		} else {
			when(configurationAdmin.getConfiguration(eq(pid), anyString())).thenReturn(configuration);
		}
		return configuration;
	}

	private void stampAsOwnedBy(Configuration configuration, String deploymentId) {
		when(configuration.getProperties())
				.thenReturn(properties(Map.of(DeploymentConfiguratorImpl.OWNER_PROPERTY, deploymentId)));
	}

	private void listConfigurationsReturns(Configuration... found) throws Exception {
		when(configurationAdmin.listConfigurations(anyString())).thenReturn(found);
	}

	private static Dictionary<String, Object> properties(Map<String, Object> values) {
		return new Hashtable<>(values);
	}

	@SuppressWarnings("unchecked")
	private static Dictionary<String, Object> captureUpdate(Configuration configuration) throws IOException {
		org.mockito.ArgumentCaptor<Dictionary<String, Object>> captor = org.mockito.ArgumentCaptor
				.forClass(Dictionary.class);
		verify(configuration).update(captor.capture());
		return captor.getValue();
	}
}
