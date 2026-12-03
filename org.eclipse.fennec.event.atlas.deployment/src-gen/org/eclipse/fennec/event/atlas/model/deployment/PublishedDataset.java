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

import org.eclipse.fennec.atlas.configuration.DcatPublication;

import org.osgi.annotation.versioning.ProviderType;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Published Dataset</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * A body of data the catalog offers, served by one or more northbound interfaces: it becomes a dcat:Dataset, with one dcat:Distribution per serving interface.
 * 
 * INTERIM until AP-UDP-11 (categories). A deployment declares one dataset for its whole holding and leaves accessPath unset, so every distribution points at the unfiltered interface root - which is what the runtime really serves today. When categories arrive, this becomes one dataset per category and the coarse one is withdrawn by the normal sync, because a dataset a previous sync published and the current plan no longer has is deleted.
 * 
 * A Dataset needs dct:title, dct:description and dct:publisher. Each derived Distribution needs dcat:accessURL and dct:license, so the referenced publication must carry a licenseUri.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getId <em>Id</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getName <em>Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getDescription <em>Description</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getAccessPath <em>Access Path</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getServedBy <em>Served By</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getPublication <em>Publication</em>}</li>
 * </ul>
 *
 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset()
 * @model
 * @generated
 */
@ProviderType
public interface PublishedDataset extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Unique identifier of this dataset, and the default DCAT identifier of its dcat:Dataset.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset_Id()
	 * @model id="true" required="true"
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getId <em>Id</em>}' attribute.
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
	 * Short name of the dataset. The dct:title default.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getName <em>Name</em>}' attribute.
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
	 * What the dataset holds. The dct:description default.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Access Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Optional path appended to each serving interface endpoint URL to build the distribution access URL. Unset means the interface root. With AP-UDP-11 this carries the per-category path or filter.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Access Path</em>' attribute.
	 * @see #setAccessPath(String)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset_AccessPath()
	 * @model
	 * @generated
	 */
	String getAccessPath();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getAccessPath <em>Access Path</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Access Path</em>' attribute.
	 * @see #getAccessPath()
	 * @generated
	 */
	void setAccessPath(String value);

	/**
	 * Returns the value of the '<em><b>Served By</b></em>' reference list.
	 * The list contents are of type {@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * The interfaces that serve this dataset. Each becomes a dcat:servesDataset link and one dcat:Distribution whose dcat:accessService points back at the interface. A dataset served by no interface has no distribution and is a diagnosed configuration error.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Served By</em>' reference list.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset_ServedBy()
	 * @model
	 * @generated
	 */
	EList<NorthboundInterface> getServedBy();

	/**
	 * Returns the value of the '<em><b>Publication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Opt-in publication of this dataset. Absent means the dataset is not published. A dataset may reference a publication of its own to override the catalog or the metadata of the interface that serves it.
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Publication</em>' reference.
	 * @see #setPublication(DcatPublication)
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getPublishedDataset_Publication()
	 * @model
	 * @generated
	 */
	DcatPublication getPublication();

	/**
	 * Sets the value of the '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getPublication <em>Publication</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Publication</em>' reference.
	 * @see #getPublication()
	 * @generated
	 */
	void setPublication(DcatPublication value);

} // PublishedDataset
