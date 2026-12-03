/*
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
 *      Data In Motion - initial API and implementation
 */
package org.eclipse.fennec.event.atlas.model.deployment;

import org.eclipse.emf.ecore.EObject;

import org.eclipse.fennec.atlas.configuration.DcatPublication;

import org.osgi.annotation.versioning.ProviderType;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Northbound Interface</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * One northbound interface of this runtime, as the catalog names it: it becomes a dcat:DataService.
 * 
 * A DataService needs dct:title, dct:publisher and dcat:endpointURL, and NOT dcat:servesDataset, so an interface with no dataset is already a complete and valid catalog entry.
 * 
 * This element DESCRIBES an interface, it does not configure one. The SensorThings REST and MQTT endpoints are still configured by the sensinact.json of a config bundle. Declaring an interface the runtime does not serve advertises an address that answers nothing.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getId <em>Id</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getName <em>Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getDescription <em>Description</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getKind <em>Kind</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointUrl <em>Endpoint Url</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointDescriptionUrl <em>Endpoint Description Url</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getPublication <em>Publication</em>}</li>
 * </ul>
 *
 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface()
 * @model
 * @generated
 */
@ProviderType
public interface NorthboundInterface extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Unique identifier of this interface, and the default DCAT identifier of its dcat:DataService.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_Id()
	 * @model id="true" required="true"
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Short name of the interface, e.g. SensorThings API. The dct:title default.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * What the interface offers. The dct:description default. A DataService does not need one, but a catalog reader does.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Which northbound interface this is. It decides how the endpoint URL and the distribution media type are derived.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind
	 * @see #setKind(NorthboundInterfaceKind)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_Kind()
	 * @model required="true"
	 * @generated
	 */
	NorthboundInterfaceKind getKind();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(NorthboundInterfaceKind value);

	/**
	 * Returns the value of the '<em><b>Endpoint Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Explicit dcat:endpointURL. Unset derives one from the public base URL of the publication component and the path of the kind.
	 * 
	 * Set it when the interface is not reachable under that base - a SensorThings MQTT broker on its own host or port is the usual case. The value must be an absolute IRI: the portal refuses a bare token, a relative path or a value holding a space.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Endpoint Url</em>' attribute.
	 * @see #setEndpointUrl(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_EndpointUrl()
	 * @model
	 * @generated
	 */
	String getEndpointUrl();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointUrl <em>Endpoint Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Endpoint Url</em>' attribute.
	 * @see #getEndpointUrl()
	 * @generated
	 */
	void setEndpointUrl(String value);

	/**
	 * Returns the value of the '<em><b>Endpoint Description Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional dcat:endpointDescription - a machine-readable description of the interface, e.g. an OpenAPI document. Unset states none.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Endpoint Description Url</em>' attribute.
	 * @see #setEndpointDescriptionUrl(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_EndpointDescriptionUrl()
	 * @model
	 * @generated
	 */
	String getEndpointDescriptionUrl();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointDescriptionUrl <em>Endpoint Description Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Endpoint Description Url</em>' attribute.
	 * @see #getEndpointDescriptionUrl()
	 * @generated
	 */
	void setEndpointDescriptionUrl(String value);

	/**
	 * Returns the value of the '<em><b>Publication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Opt-in publication of this interface: references a DcatPublication in the publications registry. Absent means the interface is not published. Nothing is published implicitly.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Publication</em>' reference.
	 * @see #setPublication(DcatPublication)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterface_Publication()
	 * @model
	 * @generated
	 */
	DcatPublication getPublication();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getPublication <em>Publication</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Publication</em>' reference.
	 * @see #getPublication()
	 * @generated
	 */
	void setPublication(DcatPublication value);

} // NorthboundInterface
