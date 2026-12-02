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
package org.eclipse.fennec.event.atlas.model.deployment.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

import org.eclipse.fennec.event.atlas.model.deployment.DcatPublication;
import org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface;
import org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Published Dataset</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl#getId <em>Id</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl#getAccessPath <em>Access Path</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl#getServedBy <em>Served By</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl#getPublication <em>Publication</em>}</li>
 * </ul>
 *
 * @generated
 */
public class PublishedDatasetImpl extends MinimalEObjectImpl.Container implements PublishedDataset {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected String id = ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected static final String DESCRIPTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDescription() <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDescription()
	 * @generated
	 * @ordered
	 */
	protected String description = DESCRIPTION_EDEFAULT;

	/**
	 * The default value of the '{@link #getAccessPath() <em>Access Path</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAccessPath()
	 * @generated
	 * @ordered
	 */
	protected static final String ACCESS_PATH_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getAccessPath() <em>Access Path</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAccessPath()
	 * @generated
	 * @ordered
	 */
	protected String accessPath = ACCESS_PATH_EDEFAULT;

	/**
	 * The cached value of the '{@link #getServedBy() <em>Served By</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServedBy()
	 * @generated
	 * @ordered
	 */
	protected EList<NorthboundInterface> servedBy;

	/**
	 * The cached value of the '{@link #getPublication() <em>Publication</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPublication()
	 * @generated
	 * @ordered
	 */
	protected DcatPublication publication;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PublishedDatasetImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DeploymentPackage.Literals.PUBLISHED_DATASET;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(String newId) {
		String oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.PUBLISHED_DATASET__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.PUBLISHED_DATASET__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDescription() {
		return description;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDescription(String newDescription) {
		String oldDescription = description;
		description = newDescription;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.PUBLISHED_DATASET__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getAccessPath() {
		return accessPath;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAccessPath(String newAccessPath) {
		String oldAccessPath = accessPath;
		accessPath = newAccessPath;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.PUBLISHED_DATASET__ACCESS_PATH, oldAccessPath, accessPath));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<NorthboundInterface> getServedBy() {
		if (servedBy == null) {
			servedBy = new EObjectResolvingEList<NorthboundInterface>(NorthboundInterface.class, this, DeploymentPackage.PUBLISHED_DATASET__SERVED_BY);
		}
		return servedBy;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DcatPublication getPublication() {
		if (publication != null && publication.eIsProxy()) {
			InternalEObject oldPublication = (InternalEObject)publication;
			publication = (DcatPublication)eResolveProxy(oldPublication);
			if (publication != oldPublication) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, DeploymentPackage.PUBLISHED_DATASET__PUBLICATION, oldPublication, publication));
			}
		}
		return publication;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public DcatPublication basicGetPublication() {
		return publication;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPublication(DcatPublication newPublication) {
		DcatPublication oldPublication = publication;
		publication = newPublication;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.PUBLISHED_DATASET__PUBLICATION, oldPublication, publication));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case DeploymentPackage.PUBLISHED_DATASET__ID:
				return getId();
			case DeploymentPackage.PUBLISHED_DATASET__NAME:
				return getName();
			case DeploymentPackage.PUBLISHED_DATASET__DESCRIPTION:
				return getDescription();
			case DeploymentPackage.PUBLISHED_DATASET__ACCESS_PATH:
				return getAccessPath();
			case DeploymentPackage.PUBLISHED_DATASET__SERVED_BY:
				return getServedBy();
			case DeploymentPackage.PUBLISHED_DATASET__PUBLICATION:
				if (resolve) return getPublication();
				return basicGetPublication();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case DeploymentPackage.PUBLISHED_DATASET__ID:
				setId((String)newValue);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__NAME:
				setName((String)newValue);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__ACCESS_PATH:
				setAccessPath((String)newValue);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__SERVED_BY:
				getServedBy().clear();
				getServedBy().addAll((Collection<? extends NorthboundInterface>)newValue);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__PUBLICATION:
				setPublication((DcatPublication)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case DeploymentPackage.PUBLISHED_DATASET__ID:
				setId(ID_EDEFAULT);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__NAME:
				setName(NAME_EDEFAULT);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__ACCESS_PATH:
				setAccessPath(ACCESS_PATH_EDEFAULT);
				return;
			case DeploymentPackage.PUBLISHED_DATASET__SERVED_BY:
				getServedBy().clear();
				return;
			case DeploymentPackage.PUBLISHED_DATASET__PUBLICATION:
				setPublication((DcatPublication)null);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case DeploymentPackage.PUBLISHED_DATASET__ID:
				return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
			case DeploymentPackage.PUBLISHED_DATASET__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case DeploymentPackage.PUBLISHED_DATASET__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case DeploymentPackage.PUBLISHED_DATASET__ACCESS_PATH:
				return ACCESS_PATH_EDEFAULT == null ? accessPath != null : !ACCESS_PATH_EDEFAULT.equals(accessPath);
			case DeploymentPackage.PUBLISHED_DATASET__SERVED_BY:
				return servedBy != null && !servedBy.isEmpty();
			case DeploymentPackage.PUBLISHED_DATASET__PUBLICATION:
				return publication != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (id: ");
		result.append(id);
		result.append(", name: ");
		result.append(name);
		result.append(", description: ");
		result.append(description);
		result.append(", accessPath: ");
		result.append(accessPath);
		result.append(')');
		return result.toString();
	}

} //PublishedDatasetImpl
