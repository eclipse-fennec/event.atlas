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
package org.eclipse.fennec.event.atlas.deployment;

/**
 * Marks a component that turns the publication section of an
 * {@code EventAtlasDeployment} into entries somewhere outside this runtime - today a DCAT
 * catalogue, tomorrow whatever else a deployment wants to announce itself to.
 * <p>
 * <b>It exists for one reason: so that a declared publication that nothing can carry out is
 * reported rather than ignored.</b> A publication handler is omittable, and its component is
 * typically {@code configuration-policy=require}, so a runtime can hold a model declaring
 * publications while no handler is installed or none is configured. Both are legitimate states,
 * and both would otherwise be perfectly silent - the worst failure for a feature whose purpose is
 * to appear in a catalogue without anybody doing anything.
 * <p>
 * {@code DeploymentConfigurator} tracks these and warns when a model declares a publication and
 * none is bound. It never calls them: handlers read the same registry themselves, so this stays a
 * marker and the deployment bundle keeps no dependency on any publication technology.
 */
public interface PublicationHandler {

	/**
	 * Service property naming the kind of publication a handler performs, so a consumer can select
	 * one with a filter without activating every handler in the runtime.
	 */
	String HANDLER_PROPERTY = "event.atlas.publication.handler";

	/**
	 * The kind of publication this handler performs, e.g. {@code dcat}. Used to name the handler in
	 * a diagnostic; it matches the component's {@link #HANDLER_PROPERTY} value.
	 *
	 * @return a short, stable kind name, never {@code null}
	 */
	String kind();
}
