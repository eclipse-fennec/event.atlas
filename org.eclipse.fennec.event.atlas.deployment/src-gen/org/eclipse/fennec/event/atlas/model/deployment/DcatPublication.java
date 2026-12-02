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

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

import org.osgi.annotation.versioning.ProviderType;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Dcat Publication</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Declares that the interface or dataset referencing this element is published as open data to a DCAT portal (DCAT.Atlas). Defined once in the publications registry and referenced from a NorthboundInterface or a PublishedDataset, so the same target catalog and metadata defaults are not repeated.
 * 
 * This class MIRRORS org.eclipse.fennec.data.atlas.configuration.DcatPublication attribute for attribute, and must stay that way. AP-UDP-9 merges the two configuration models; an identical class makes that merge a move instead of a rewrite. Put nothing event.atlas-specific here - it belongs on the referencing side.
 * 
 * Deliberately plain data: an id, a catalog name and a handful of metadata overrides. The mapping to dcat:Dataset and dcat:DataService lives in the omittable publication bundle - this model must never depend on a DCAT model. Metadata left unset is derived from the referencing element; an explicit value wins over a derived one.
 * 
 * The portal endpoint itself - base URL, credentials, timeouts - is NOT configured here. It is the ConfigAdmin configuration of the dcat.atlas client.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getId <em>Id</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getCatalog <em>Catalog</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPortal <em>Portal</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getIdentifier <em>Identifier</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getTitle <em>Title</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getDescription <em>Description</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLanguage <em>Language</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getKeywords <em>Keywords</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getThemes <em>Themes</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherName <em>Publisher Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherUri <em>Publisher Uri</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderName <em>Rights Holder Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderUri <em>Rights Holder Uri</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactName <em>Contact Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactEmail <em>Contact Email</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactUrl <em>Contact Url</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLicenseUri <em>License Uri</em>}</li>
 * </ul>
 *
 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication()
 * @model
 * @generated
 */
@ProviderType
public interface DcatPublication extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Unique identifier of this publication declaration.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Id()
	 * @model id="true" required="true"
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Catalog</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Identifier of the target catalog in the portal the published entries are linked into. The catalog is expected to exist - creating catalogs is out of scope.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Catalog</em>' attribute.
	 * @see #setCatalog(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Catalog()
	 * @model required="true"
	 * @generated
	 */
	String getCatalog();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getCatalog <em>Catalog</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Catalog</em>' attribute.
	 * @see #getCatalog()
	 * @generated
	 */
	void setCatalog(String value);

	/**
	 * Returns the value of the '<em><b>Portal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Logical name of the portal to publish to, matching the dcat.portal service property of a configured dcat.atlas client. Unset means the single configured client; with more than one client configured, an unset portal is a configuration error.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Portal</em>' attribute.
	 * @see #setPortal(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Portal()
	 * @model
	 * @generated
	 */
	String getPortal();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPortal <em>Portal</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Portal</em>' attribute.
	 * @see #getPortal()
	 * @generated
	 */
	void setPortal(String value);

	/**
	 * Returns the value of the '<em><b>Identifier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional override of the DCAT identifier (the last PUT path segment). Unset means the id of the published element. Must be stable and deterministic - it survives restarts, configuration reloads and redeployments.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Identifier</em>' attribute.
	 * @see #setIdentifier(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Identifier()
	 * @model
	 * @generated
	 */
	String getIdentifier();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getIdentifier <em>Identifier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Identifier</em>' attribute.
	 * @see #getIdentifier()
	 * @generated
	 */
	void setIdentifier(String value);

	/**
	 * Returns the value of the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Explicit dct:title override. Unset derives from the referencing element name.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Title</em>' attribute.
	 * @see #setTitle(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Title()
	 * @model
	 * @generated
	 */
	String getTitle();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getTitle <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Title</em>' attribute.
	 * @see #getTitle()
	 * @generated
	 */
	void setTitle(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Explicit dct:description override. Unset derives from the referencing element description.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Language</b></em>' attribute.
	 * The default value is <code>"en"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Language tag of the published plain literals (title, description, keywords).
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Language</em>' attribute.
	 * @see #setLanguage(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Language()
	 * @model default="en"
	 * @generated
	 */
	String getLanguage();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLanguage <em>Language</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Language</em>' attribute.
	 * @see #getLanguage()
	 * @generated
	 */
	void setLanguage(String value);

	/**
	 * Returns the value of the '<em><b>Keywords</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * dcat:keyword entries of the published dataset(s).
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Keywords</em>' attribute list.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Keywords()
	 * @model
	 * @generated
	 */
	EList<String> getKeywords();

	/**
	 * Returns the value of the '<em><b>Themes</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * dcat:theme IRIs of the published dataset(s), e.g. an EU data theme vocabulary entry.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Themes</em>' attribute list.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_Themes()
	 * @model
	 * @generated
	 */
	EList<String> getThemes();

	/**
	 * Returns the value of the '<em><b>Publisher Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Name of the dct:publisher (a foaf:Agent). Mandatory for publication by the portal shapes and not derivable - a publication without one is a diagnosed configuration error.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Publisher Name</em>' attribute.
	 * @see #setPublisherName(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_PublisherName()
	 * @model
	 * @generated
	 */
	String getPublisherName();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherName <em>Publisher Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Publisher Name</em>' attribute.
	 * @see #getPublisherName()
	 * @generated
	 */
	void setPublisherName(String value);

	/**
	 * Returns the value of the '<em><b>Publisher Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional IRI identifying the publisher agent.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Publisher Uri</em>' attribute.
	 * @see #setPublisherUri(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_PublisherUri()
	 * @model
	 * @generated
	 */
	String getPublisherUri();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherUri <em>Publisher Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Publisher Uri</em>' attribute.
	 * @see #getPublisherUri()
	 * @generated
	 */
	void setPublisherUri(String value);

	/**
	 * Returns the value of the '<em><b>Rights Holder Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional name of the dct:rightsHolder (a foaf:Agent): who owns or manages the rights over the published entries, where that is somebody other than the publisher. Unset means no rights holder is stated.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Rights Holder Name</em>' attribute.
	 * @see #setRightsHolderName(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_RightsHolderName()
	 * @model
	 * @generated
	 */
	String getRightsHolderName();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderName <em>Rights Holder Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rights Holder Name</em>' attribute.
	 * @see #getRightsHolderName()
	 * @generated
	 */
	void setRightsHolderName(String value);

	/**
	 * Returns the value of the '<em><b>Rights Holder Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional IRI identifying the rights holder agent. Only used together with rightsHolderName.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Rights Holder Uri</em>' attribute.
	 * @see #setRightsHolderUri(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_RightsHolderUri()
	 * @model
	 * @generated
	 */
	String getRightsHolderUri();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderUri <em>Rights Holder Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Rights Holder Uri</em>' attribute.
	 * @see #getRightsHolderUri()
	 * @generated
	 */
	void setRightsHolderUri(String value);

	/**
	 * Returns the value of the '<em><b>Contact Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional formatted name (vcard:fn) of the dcat:contactPoint (a vcard:Organization). A contact point is stated when at least one of contactName, contactEmail and contactUrl is set.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Contact Name</em>' attribute.
	 * @see #setContactName(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_ContactName()
	 * @model
	 * @generated
	 */
	String getContactName();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactName <em>Contact Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Contact Name</em>' attribute.
	 * @see #getContactName()
	 * @generated
	 */
	void setContactName(String value);

	/**
	 * Returns the value of the '<em><b>Contact Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional e-mail address of the contact point (vcard:hasEmail). A plain address is published as a mailto: IRI.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Contact Email</em>' attribute.
	 * @see #setContactEmail(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_ContactEmail()
	 * @model
	 * @generated
	 */
	String getContactEmail();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactEmail <em>Contact Email</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Contact Email</em>' attribute.
	 * @see #getContactEmail()
	 * @generated
	 */
	void setContactEmail(String value);

	/**
	 * Returns the value of the '<em><b>Contact Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional web page of the contact point (vcard:hasURL), e.g. a contact form.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Contact Url</em>' attribute.
	 * @see #setContactUrl(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_ContactUrl()
	 * @model
	 * @generated
	 */
	String getContactUrl();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactUrl <em>Contact Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Contact Url</em>' attribute.
	 * @see #getContactUrl()
	 * @generated
	 */
	void setContactUrl(String value);

	/**
	 * Returns the value of the '<em><b>License Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * License IRI of the published distributions. Mandatory for a distribution by the portal shapes - a dataset that is served needs one.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>License Uri</em>' attribute.
	 * @see #setLicenseUri(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getDcatPublication_LicenseUri()
	 * @model
	 * @generated
	 */
	String getLicenseUri();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLicenseUri <em>License Uri</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>License Uri</em>' attribute.
	 * @see #getLicenseUri()
	 * @generated
	 */
	void setLicenseUri(String value);

} // DcatPublication
