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

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.fennec.event.atlas.model.deployment.DcatPublication;
import org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface;
import org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Northbound Interface</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getId <em>Id</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getDescription <em>Description</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getKind <em>Kind</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getEndpointUrl <em>Endpoint Url</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getEndpointDescriptionUrl <em>Endpoint Description Url</em>}</li>
 *   <li>{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl#getPublication <em>Publication</em>}</li>
 * </ul>
 *
 * @generated
 */
public class NorthboundInterfaceImpl extends MinimalEObjectImpl.Container implements NorthboundInterface {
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
	 * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected static final NorthboundInterfaceKind KIND_EDEFAULT = NorthboundInterfaceKind.SENSORTHINGS_REST;

	/**
	 * The cached value of the '{@link #getKind() <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getKind()
	 * @generated
	 * @ordered
	 */
	protected NorthboundInterfaceKind kind = KIND_EDEFAULT;

	/**
	 * The default value of the '{@link #getEndpointUrl() <em>Endpoint Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndpointUrl()
	 * @generated
	 * @ordered
	 */
	protected static final String ENDPOINT_URL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEndpointUrl() <em>Endpoint Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndpointUrl()
	 * @generated
	 * @ordered
	 */
	protected String endpointUrl = ENDPOINT_URL_EDEFAULT;

	/**
	 * The default value of the '{@link #getEndpointDescriptionUrl() <em>Endpoint Description Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndpointDescriptionUrl()
	 * @generated
	 * @ordered
	 */
	protected static final String ENDPOINT_DESCRIPTION_URL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEndpointDescriptionUrl() <em>Endpoint Description Url</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndpointDescriptionUrl()
	 * @generated
	 * @ordered
	 */
	protected String endpointDescriptionUrl = ENDPOINT_DESCRIPTION_URL_EDEFAULT;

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
	protected NorthboundInterfaceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return DeploymentPackage.Literals.NORTHBOUND_INTERFACE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__ID, oldId, id));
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
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__NAME, oldName, name));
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
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__DESCRIPTION, oldDescription, description));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NorthboundInterfaceKind getKind() {
		return kind;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setKind(NorthboundInterfaceKind newKind) {
		NorthboundInterfaceKind oldKind = kind;
		kind = newKind == null ? KIND_EDEFAULT : newKind;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__KIND, oldKind, kind));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEndpointUrl() {
		return endpointUrl;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEndpointUrl(String newEndpointUrl) {
		String oldEndpointUrl = endpointUrl;
		endpointUrl = newEndpointUrl;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_URL, oldEndpointUrl, endpointUrl));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEndpointDescriptionUrl() {
		return endpointDescriptionUrl;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEndpointDescriptionUrl(String newEndpointDescriptionUrl) {
		String oldEndpointDescriptionUrl = endpointDescriptionUrl;
		endpointDescriptionUrl = newEndpointDescriptionUrl;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL, oldEndpointDescriptionUrl, endpointDescriptionUrl));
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, DeploymentPackage.NORTHBOUND_INTERFACE__PUBLICATION, oldPublication, publication));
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
			eNotify(new ENotificationImpl(this, Notification.SET, DeploymentPackage.NORTHBOUND_INTERFACE__PUBLICATION, oldPublication, publication));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case DeploymentPackage.NORTHBOUND_INTERFACE__ID:
				return getId();
			case DeploymentPackage.NORTHBOUND_INTERFACE__NAME:
				return getName();
			case DeploymentPackage.NORTHBOUND_INTERFACE__DESCRIPTION:
				return getDescription();
			case DeploymentPackage.NORTHBOUND_INTERFACE__KIND:
				return getKind();
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_URL:
				return getEndpointUrl();
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL:
				return getEndpointDescriptionUrl();
			case DeploymentPackage.NORTHBOUND_INTERFACE__PUBLICATION:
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
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case DeploymentPackage.NORTHBOUND_INTERFACE__ID:
				setId((String)newValue);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__NAME:
				setName((String)newValue);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__DESCRIPTION:
				setDescription((String)newValue);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__KIND:
				setKind((NorthboundInterfaceKind)newValue);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_URL:
				setEndpointUrl((String)newValue);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL:
				setEndpointDescriptionUrl((String)newValue);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__PUBLICATION:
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
			case DeploymentPackage.NORTHBOUND_INTERFACE__ID:
				setId(ID_EDEFAULT);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__DESCRIPTION:
				setDescription(DESCRIPTION_EDEFAULT);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__KIND:
				setKind(KIND_EDEFAULT);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_URL:
				setEndpointUrl(ENDPOINT_URL_EDEFAULT);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL:
				setEndpointDescriptionUrl(ENDPOINT_DESCRIPTION_URL_EDEFAULT);
				return;
			case DeploymentPackage.NORTHBOUND_INTERFACE__PUBLICATION:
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
			case DeploymentPackage.NORTHBOUND_INTERFACE__ID:
				return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
			case DeploymentPackage.NORTHBOUND_INTERFACE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case DeploymentPackage.NORTHBOUND_INTERFACE__DESCRIPTION:
				return DESCRIPTION_EDEFAULT == null ? description != null : !DESCRIPTION_EDEFAULT.equals(description);
			case DeploymentPackage.NORTHBOUND_INTERFACE__KIND:
				return kind != KIND_EDEFAULT;
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_URL:
				return ENDPOINT_URL_EDEFAULT == null ? endpointUrl != null : !ENDPOINT_URL_EDEFAULT.equals(endpointUrl);
			case DeploymentPackage.NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL:
				return ENDPOINT_DESCRIPTION_URL_EDEFAULT == null ? endpointDescriptionUrl != null : !ENDPOINT_DESCRIPTION_URL_EDEFAULT.equals(endpointDescriptionUrl);
			case DeploymentPackage.NORTHBOUND_INTERFACE__PUBLICATION:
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
		result.append(", kind: ");
		result.append(kind);
		result.append(", endpointUrl: ");
		result.append(endpointUrl);
		result.append(", endpointDescriptionUrl: ");
		result.append(endpointDescriptionUrl);
		result.append(')');
		return result.toString();
	}

} //NorthboundInterfaceImpl
