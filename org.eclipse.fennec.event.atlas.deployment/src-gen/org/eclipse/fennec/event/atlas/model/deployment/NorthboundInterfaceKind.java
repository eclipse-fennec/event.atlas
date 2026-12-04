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

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

import org.osgi.annotation.versioning.ProviderType;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Northbound Interface Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * <!-- begin-model-doc -->
 * A northbound interface this runtime serves, as the DCAT catalog names it.
 * 
 * The kind decides how an endpoint URL and a distribution media type are derived when the interface declares none, so an interface of a kind the publication bundle does not know cannot be published. OTLP is not here yet - it arrives with the OpenTelemetry northbound adapter.
 * <!-- end-model-doc -->
 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentPackage#getNorthboundInterfaceKind()
 * @model
 * @generated
 */
@ProviderType
public enum NorthboundInterfaceKind implements Enumerator {
	/**
	 * The '<em><b>SENSORTHINGS REST</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SENSORTHINGS_REST_VALUE
	 * @generated
	 * @ordered
	 */
	SENSORTHINGS_REST(0, "SENSORTHINGS_REST", "SENSORTHINGS_REST"),

	/**
	 * The '<em><b>SENSORTHINGS MQTT</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SENSORTHINGS_MQTT_VALUE
	 * @generated
	 * @ordered
	 */
	SENSORTHINGS_MQTT(1, "SENSORTHINGS_MQTT", "SENSORTHINGS_MQTT"),

	/**
	 * The '<em><b>NORTHBOUND REST</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NORTHBOUND_REST_VALUE
	 * @generated
	 * @ordered
	 */
	NORTHBOUND_REST(2, "NORTHBOUND_REST", "NORTHBOUND_REST");

	/**
	 * The '<em><b>SENSORTHINGS REST</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SENSORTHINGS_REST
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SENSORTHINGS_REST_VALUE = 0;

	/**
	 * The '<em><b>SENSORTHINGS MQTT</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SENSORTHINGS_MQTT
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int SENSORTHINGS_MQTT_VALUE = 1;

	/**
	 * The '<em><b>NORTHBOUND REST</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NORTHBOUND_REST
	 * @model
	 * @generated
	 * @ordered
	 */
	public static final int NORTHBOUND_REST_VALUE = 2;

	/**
	 * An array of all the '<em><b>Northbound Interface Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final NorthboundInterfaceKind[] VALUES_ARRAY =
		new NorthboundInterfaceKind[] {
			SENSORTHINGS_REST,
			SENSORTHINGS_MQTT,
			NORTHBOUND_REST,
		};

	/**
	 * A public read-only list of all the '<em><b>Northbound Interface Kind</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<NorthboundInterfaceKind> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Northbound Interface Kind</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static NorthboundInterfaceKind get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			NorthboundInterfaceKind result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Northbound Interface Kind</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static NorthboundInterfaceKind getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			NorthboundInterfaceKind result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Northbound Interface Kind</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static NorthboundInterfaceKind get(int value) {
		switch (value) {
			case SENSORTHINGS_REST_VALUE: return SENSORTHINGS_REST;
			case SENSORTHINGS_MQTT_VALUE: return SENSORTHINGS_MQTT;
			case NORTHBOUND_REST_VALUE: return NORTHBOUND_REST;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private NorthboundInterfaceKind(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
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
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //NorthboundInterfaceKind
