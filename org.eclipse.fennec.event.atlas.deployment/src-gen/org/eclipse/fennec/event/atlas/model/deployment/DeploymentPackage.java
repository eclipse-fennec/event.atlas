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


import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.fennec.emf.osgi.annotation.provide.EPackage;

import org.osgi.annotation.versioning.ProviderType;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.eclipse.fennec.event.atlas.model.deployment.DeploymentFactory
 * @model kind="package"
 * @generated
 */
@ProviderType
@EPackage(uri = DeploymentPackage.eNS_URI, fingerprint = "fp1:7dc2e2052b5e0b7f1c5aa492c28ab4b4916700c53d1f9e9bfd75a83c322ed396", genModel = "/model/event-atlas-deployment.genmodel", genModelSourceLocations = {"model/event-atlas-deployment.genmodel","org.eclipse.fennec.event.atlas.deployment/model/event-atlas-deployment.genmodel"}, ecore = "/model/event-atlas-deployment.ecore", ecoreSourceLocations = "/model/event-atlas-deployment.ecore")
public interface DeploymentPackage extends org.eclipse.emf.ecore.EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "deployment";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://fennec.eclipse.org/event.atlas/deployment/1.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "deployment";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	DeploymentPackage eINSTANCE = org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl.init();

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.EventAtlasDeploymentImpl <em>Event Atlas Deployment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.EventAtlasDeploymentImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getEventAtlasDeployment()
	 * @generated
	 */
	int EVENT_ATLAS_DEPLOYMENT = 0;

	/**
	 * The feature id for the '<em><b>Deployment Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__DEPLOYMENT_ID = 0;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__DESCRIPTION = 1;

	/**
	 * The feature id for the '<em><b>Http</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__HTTP = 2;

	/**
	 * The feature id for the '<em><b>Atlas</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__ATLAS = 3;

	/**
	 * The feature id for the '<em><b>Brokers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__BROKERS = 4;

	/**
	 * The feature id for the '<em><b>Channels</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__CHANNELS = 5;

	/**
	 * The feature id for the '<em><b>History</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__HISTORY = 6;

	/**
	 * The feature id for the '<em><b>Inference</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__INFERENCE = 7;

	/**
	 * The feature id for the '<em><b>Publications</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__PUBLICATIONS = 8;

	/**
	 * The feature id for the '<em><b>Interfaces</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__INTERFACES = 9;

	/**
	 * The feature id for the '<em><b>Datasets</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT__DATASETS = 10;

	/**
	 * The number of structural features of the '<em>Event Atlas Deployment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT_FEATURE_COUNT = 11;

	/**
	 * The number of operations of the '<em>Event Atlas Deployment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVENT_ATLAS_DEPLOYMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HttpEndpointImpl <em>Http Endpoint</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HttpEndpointImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHttpEndpoint()
	 * @generated
	 */
	int HTTP_ENDPOINT = 1;

	/**
	 * The feature id for the '<em><b>Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT__PORT = 0;

	/**
	 * The feature id for the '<em><b>Host</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT__HOST = 1;

	/**
	 * The feature id for the '<em><b>Context Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT__CONTEXT_PATH = 2;

	/**
	 * The feature id for the '<em><b>Rest Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT__REST_PATH = 3;

	/**
	 * The feature id for the '<em><b>Whiteboard Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT__WHITEBOARD_NAME = 4;

	/**
	 * The feature id for the '<em><b>Allow Anonymous</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT__ALLOW_ANONYMOUS = 5;

	/**
	 * The number of structural features of the '<em>Http Endpoint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Http Endpoint</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HTTP_ENDPOINT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.AtlasBindingImpl <em>Atlas Binding</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.AtlasBindingImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getAtlasBinding()
	 * @generated
	 */
	int ATLAS_BINDING = 2;

	/**
	 * The feature id for the '<em><b>Base Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__BASE_URI = 0;

	/**
	 * The feature id for the '<em><b>Scope</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__SCOPE = 1;

	/**
	 * The feature id for the '<em><b>Stage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__STAGE = 2;

	/**
	 * The feature id for the '<em><b>Mapping Registries</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__MAPPING_REGISTRIES = 3;

	/**
	 * The feature id for the '<em><b>Prefetch Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__PREFETCH_MODE = 4;

	/**
	 * The feature id for the '<em><b>Required Ns Uris</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__REQUIRED_NS_URIS = 5;

	/**
	 * The feature id for the '<em><b>Drift Check Interval Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__DRIFT_CHECK_INTERVAL_MS = 6;

	/**
	 * The feature id for the '<em><b>Refresh Interval Ms</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING__REFRESH_INTERVAL_MS = 7;

	/**
	 * The number of structural features of the '<em>Atlas Binding</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Atlas Binding</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ATLAS_BINDING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.MqttBrokerImpl <em>Mqtt Broker</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.MqttBrokerImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getMqttBroker()
	 * @generated
	 */
	int MQTT_BROKER = 3;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__ID = 0;

	/**
	 * The feature id for the '<em><b>Protocol</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__PROTOCOL = 1;

	/**
	 * The feature id for the '<em><b>Host</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__HOST = 2;

	/**
	 * The feature id for the '<em><b>Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__PORT = 3;

	/**
	 * The feature id for the '<em><b>User</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__USER = 4;

	/**
	 * The feature id for the '<em><b>Password Variable</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__PASSWORD_VARIABLE = 5;

	/**
	 * The feature id for the '<em><b>Topics</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER__TOPICS = 6;

	/**
	 * The number of structural features of the '<em>Mqtt Broker</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER_FEATURE_COUNT = 7;

	/**
	 * The number of operations of the '<em>Mqtt Broker</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MQTT_BROKER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.IngestChannelImpl <em>Ingest Channel</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.IngestChannelImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getIngestChannel()
	 * @generated
	 */
	int INGEST_CHANNEL = 4;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL__NAME = 0;

	/**
	 * The feature id for the '<em><b>Transport</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL__TRANSPORT = 1;

	/**
	 * The feature id for the '<em><b>Format</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL__FORMAT = 2;

	/**
	 * The feature id for the '<em><b>Broker Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL__BROKER_ID = 3;

	/**
	 * The feature id for the '<em><b>Topics</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL__TOPICS = 4;

	/**
	 * The feature id for the '<em><b>Codec Type Map Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL__CODEC_TYPE_MAP_ID = 5;

	/**
	 * The number of structural features of the '<em>Ingest Channel</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Ingest Channel</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGEST_CHANNEL_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryConfigImpl <em>History Config</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryConfigImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHistoryConfig()
	 * @generated
	 */
	int HISTORY_CONFIG = 5;

	/**
	 * The feature id for the '<em><b>Provider Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_CONFIG__PROVIDER_NAME = 0;

	/**
	 * The feature id for the '<em><b>Storage</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_CONFIG__STORAGE = 1;

	/**
	 * The feature id for the '<em><b>Filters</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_CONFIG__FILTERS = 2;

	/**
	 * The feature id for the '<em><b>Housekeeping</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_CONFIG__HOUSEKEEPING = 3;

	/**
	 * The number of structural features of the '<em>History Config</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_CONFIG_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>History Config</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_CONFIG_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryStorageImpl <em>History Storage</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryStorageImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHistoryStorage()
	 * @generated
	 */
	int HISTORY_STORAGE = 6;

	/**
	 * The feature id for the '<em><b>Max Page Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_STORAGE__MAX_PAGE_SIZE = 0;

	/**
	 * The feature id for the '<em><b>Include Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_STORAGE__INCLUDE_RESOURCES = 1;

	/**
	 * The feature id for the '<em><b>Exclude Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_STORAGE__EXCLUDE_RESOURCES = 2;

	/**
	 * The number of structural features of the '<em>History Storage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_STORAGE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>History Storage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORY_STORAGE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.TimescaleStorageImpl <em>Timescale Storage</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.TimescaleStorageImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getTimescaleStorage()
	 * @generated
	 */
	int TIMESCALE_STORAGE = 7;

	/**
	 * The feature id for the '<em><b>Max Page Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__MAX_PAGE_SIZE = HISTORY_STORAGE__MAX_PAGE_SIZE;

	/**
	 * The feature id for the '<em><b>Include Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__INCLUDE_RESOURCES = HISTORY_STORAGE__INCLUDE_RESOURCES;

	/**
	 * The feature id for the '<em><b>Exclude Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__EXCLUDE_RESOURCES = HISTORY_STORAGE__EXCLUDE_RESOURCES;

	/**
	 * The feature id for the '<em><b>Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__URL = HISTORY_STORAGE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Host</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__HOST = HISTORY_STORAGE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__PORT = HISTORY_STORAGE_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Database</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__DATABASE = HISTORY_STORAGE_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>User</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__USER = HISTORY_STORAGE_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Password Variable</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE__PASSWORD_VARIABLE = HISTORY_STORAGE_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Timescale Storage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE_FEATURE_COUNT = HISTORY_STORAGE_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>Timescale Storage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMESCALE_STORAGE_OPERATION_COUNT = HISTORY_STORAGE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.InMemoryStorageImpl <em>In Memory Storage</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.InMemoryStorageImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getInMemoryStorage()
	 * @generated
	 */
	int IN_MEMORY_STORAGE = 8;

	/**
	 * The feature id for the '<em><b>Max Page Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_MEMORY_STORAGE__MAX_PAGE_SIZE = HISTORY_STORAGE__MAX_PAGE_SIZE;

	/**
	 * The feature id for the '<em><b>Include Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_MEMORY_STORAGE__INCLUDE_RESOURCES = HISTORY_STORAGE__INCLUDE_RESOURCES;

	/**
	 * The feature id for the '<em><b>Exclude Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_MEMORY_STORAGE__EXCLUDE_RESOURCES = HISTORY_STORAGE__EXCLUDE_RESOURCES;

	/**
	 * The feature id for the '<em><b>Max Values Per Resource</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_MEMORY_STORAGE__MAX_VALUES_PER_RESOURCE = HISTORY_STORAGE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>In Memory Storage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_MEMORY_STORAGE_FEATURE_COUNT = HISTORY_STORAGE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>In Memory Storage</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IN_MEMORY_STORAGE_OPERATION_COUNT = HISTORY_STORAGE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HistorizationFilterImpl <em>Historization Filter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HistorizationFilterImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHistorizationFilter()
	 * @generated
	 */
	int HISTORIZATION_FILTER = 9;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__NAME = 0;

	/**
	 * The feature id for the '<em><b>Targets</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__TARGETS = 1;

	/**
	 * The feature id for the '<em><b>Include Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__INCLUDE_RESOURCES = 2;

	/**
	 * The feature id for the '<em><b>Exclude Resources</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__EXCLUDE_RESOURCES = 3;

	/**
	 * The feature id for the '<em><b>Change Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__CHANGE_MODE = 4;

	/**
	 * The feature id for the '<em><b>Change Threshold</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__CHANGE_THRESHOLD = 5;

	/**
	 * The feature id for the '<em><b>Change Threshold Percent</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__CHANGE_THRESHOLD_PERCENT = 6;

	/**
	 * The feature id for the '<em><b>Change Max Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER__CHANGE_MAX_INTERVAL = 7;

	/**
	 * The number of structural features of the '<em>Historization Filter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Historization Filter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTORIZATION_FILTER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HousekeepingPolicyImpl <em>Housekeeping Policy</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HousekeepingPolicyImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHousekeepingPolicy()
	 * @generated
	 */
	int HOUSEKEEPING_POLICY = 10;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY__NAME = 0;

	/**
	 * The feature id for the '<em><b>Targets</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY__TARGETS = 1;

	/**
	 * The feature id for the '<em><b>Retention Period</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY__RETENTION_PERIOD = 2;

	/**
	 * The feature id for the '<em><b>Keep Count</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY__KEEP_COUNT = 3;

	/**
	 * The feature id for the '<em><b>Max Delete</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY__MAX_DELETE = 4;

	/**
	 * The feature id for the '<em><b>Schedule Period</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY__SCHEDULE_PERIOD = 5;

	/**
	 * The number of structural features of the '<em>Housekeeping Policy</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Housekeeping Policy</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOUSEKEEPING_POLICY_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.InferenceConfigImpl <em>Inference Config</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.InferenceConfigImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getInferenceConfig()
	 * @generated
	 */
	int INFERENCE_CONFIG = 11;

	/**
	 * The feature id for the '<em><b>Sampling Enabled</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INFERENCE_CONFIG__SAMPLING_ENABLED = 0;

	/**
	 * The feature id for the '<em><b>Namespace</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INFERENCE_CONFIG__NAMESPACE = 1;

	/**
	 * The feature id for the '<em><b>Max Runs Per Interval</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INFERENCE_CONFIG__MAX_RUNS_PER_INTERVAL = 2;

	/**
	 * The number of structural features of the '<em>Inference Config</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INFERENCE_CONFIG_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Inference Config</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INFERENCE_CONFIG_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.DcatPublicationImpl <em>Dcat Publication</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DcatPublicationImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getDcatPublication()
	 * @generated
	 */
	int DCAT_PUBLICATION = 12;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__ID = 0;

	/**
	 * The feature id for the '<em><b>Catalog</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__CATALOG = 1;

	/**
	 * The feature id for the '<em><b>Portal</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__PORTAL = 2;

	/**
	 * The feature id for the '<em><b>Identifier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__IDENTIFIER = 3;

	/**
	 * The feature id for the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__TITLE = 4;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__DESCRIPTION = 5;

	/**
	 * The feature id for the '<em><b>Language</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__LANGUAGE = 6;

	/**
	 * The feature id for the '<em><b>Keywords</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__KEYWORDS = 7;

	/**
	 * The feature id for the '<em><b>Themes</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__THEMES = 8;

	/**
	 * The feature id for the '<em><b>Publisher Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__PUBLISHER_NAME = 9;

	/**
	 * The feature id for the '<em><b>Publisher Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__PUBLISHER_URI = 10;

	/**
	 * The feature id for the '<em><b>Rights Holder Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__RIGHTS_HOLDER_NAME = 11;

	/**
	 * The feature id for the '<em><b>Rights Holder Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__RIGHTS_HOLDER_URI = 12;

	/**
	 * The feature id for the '<em><b>Contact Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__CONTACT_NAME = 13;

	/**
	 * The feature id for the '<em><b>Contact Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__CONTACT_EMAIL = 14;

	/**
	 * The feature id for the '<em><b>Contact Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__CONTACT_URL = 15;

	/**
	 * The feature id for the '<em><b>License Uri</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION__LICENSE_URI = 16;

	/**
	 * The number of structural features of the '<em>Dcat Publication</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION_FEATURE_COUNT = 17;

	/**
	 * The number of operations of the '<em>Dcat Publication</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DCAT_PUBLICATION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl <em>Northbound Interface</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getNorthboundInterface()
	 * @generated
	 */
	int NORTHBOUND_INTERFACE = 13;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__ID = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__NAME = 1;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__DESCRIPTION = 2;

	/**
	 * The feature id for the '<em><b>Kind</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__KIND = 3;

	/**
	 * The feature id for the '<em><b>Endpoint Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__ENDPOINT_URL = 4;

	/**
	 * The feature id for the '<em><b>Endpoint Description Url</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL = 5;

	/**
	 * The feature id for the '<em><b>Publication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE__PUBLICATION = 6;

	/**
	 * The number of structural features of the '<em>Northbound Interface</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE_FEATURE_COUNT = 7;

	/**
	 * The number of operations of the '<em>Northbound Interface</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NORTHBOUND_INTERFACE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl <em>Published Dataset</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getPublishedDataset()
	 * @generated
	 */
	int PUBLISHED_DATASET = 14;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET__ID = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET__NAME = 1;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET__DESCRIPTION = 2;

	/**
	 * The feature id for the '<em><b>Access Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET__ACCESS_PATH = 3;

	/**
	 * The feature id for the '<em><b>Served By</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET__SERVED_BY = 4;

	/**
	 * The feature id for the '<em><b>Publication</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET__PUBLICATION = 5;

	/**
	 * The number of structural features of the '<em>Published Dataset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Published Dataset</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PUBLISHED_DATASET_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.PrefetchMode <em>Prefetch Mode</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PrefetchMode
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getPrefetchMode()
	 * @generated
	 */
	int PREFETCH_MODE = 15;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.ChannelTransport <em>Channel Transport</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.ChannelTransport
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getChannelTransport()
	 * @generated
	 */
	int CHANNEL_TRANSPORT = 16;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.PayloadFormat <em>Payload Format</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PayloadFormat
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getPayloadFormat()
	 * @generated
	 */
	int PAYLOAD_FORMAT = 17;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.ChangeMode <em>Change Mode</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.ChangeMode
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getChangeMode()
	 * @generated
	 */
	int CHANGE_MODE = 18;

	/**
	 * The meta object id for the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind <em>Northbound Interface Kind</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getNorthboundInterfaceKind()
	 * @generated
	 */
	int NORTHBOUND_INTERFACE_KIND = 19;

	/**
	 * The meta object id for the '<em>EDuration</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.lang.String
	 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getEDuration()
	 * @generated
	 */
	int EDURATION = 20;


	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment <em>Event Atlas Deployment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Event Atlas Deployment</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment
	 * @generated
	 */
	EClass getEventAtlasDeployment();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getDeploymentId <em>Deployment Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Deployment Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getDeploymentId()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EAttribute getEventAtlasDeployment_DeploymentId();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getDescription()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EAttribute getEventAtlasDeployment_Description();

	/**
	 * Returns the meta object for the containment reference '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getHttp <em>Http</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Http</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getHttp()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Http();

	/**
	 * Returns the meta object for the containment reference '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getAtlas <em>Atlas</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Atlas</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getAtlas()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Atlas();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getBrokers <em>Brokers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Brokers</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getBrokers()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Brokers();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getChannels <em>Channels</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Channels</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getChannels()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Channels();

	/**
	 * Returns the meta object for the containment reference '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getHistory <em>History</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>History</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getHistory()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_History();

	/**
	 * Returns the meta object for the containment reference '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getInference <em>Inference</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Inference</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getInference()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Inference();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getPublications <em>Publications</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Publications</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getPublications()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Publications();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getInterfaces <em>Interfaces</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Interfaces</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getInterfaces()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Interfaces();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getDatasets <em>Datasets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Datasets</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.EventAtlasDeployment#getDatasets()
	 * @see #getEventAtlasDeployment()
	 * @generated
	 */
	EReference getEventAtlasDeployment_Datasets();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint <em>Http Endpoint</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Http Endpoint</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint
	 * @generated
	 */
	EClass getHttpEndpoint();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getPort <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Port</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getPort()
	 * @see #getHttpEndpoint()
	 * @generated
	 */
	EAttribute getHttpEndpoint_Port();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getHost <em>Host</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Host</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getHost()
	 * @see #getHttpEndpoint()
	 * @generated
	 */
	EAttribute getHttpEndpoint_Host();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getContextPath <em>Context Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Context Path</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getContextPath()
	 * @see #getHttpEndpoint()
	 * @generated
	 */
	EAttribute getHttpEndpoint_ContextPath();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getRestPath <em>Rest Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rest Path</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getRestPath()
	 * @see #getHttpEndpoint()
	 * @generated
	 */
	EAttribute getHttpEndpoint_RestPath();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getWhiteboardName <em>Whiteboard Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Whiteboard Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#getWhiteboardName()
	 * @see #getHttpEndpoint()
	 * @generated
	 */
	EAttribute getHttpEndpoint_WhiteboardName();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#isAllowAnonymous <em>Allow Anonymous</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Allow Anonymous</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HttpEndpoint#isAllowAnonymous()
	 * @see #getHttpEndpoint()
	 * @generated
	 */
	EAttribute getHttpEndpoint_AllowAnonymous();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding <em>Atlas Binding</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Atlas Binding</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding
	 * @generated
	 */
	EClass getAtlasBinding();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getBaseUri <em>Base Uri</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Base Uri</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getBaseUri()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_BaseUri();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getScope <em>Scope</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Scope</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getScope()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_Scope();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getStage <em>Stage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stage</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getStage()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_Stage();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getMappingRegistries <em>Mapping Registries</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Mapping Registries</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getMappingRegistries()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_MappingRegistries();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getPrefetchMode <em>Prefetch Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Prefetch Mode</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getPrefetchMode()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_PrefetchMode();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getRequiredNsUris <em>Required Ns Uris</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Required Ns Uris</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getRequiredNsUris()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_RequiredNsUris();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getDriftCheckIntervalMs <em>Drift Check Interval Ms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Drift Check Interval Ms</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getDriftCheckIntervalMs()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_DriftCheckIntervalMs();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getRefreshIntervalMs <em>Refresh Interval Ms</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Refresh Interval Ms</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.AtlasBinding#getRefreshIntervalMs()
	 * @see #getAtlasBinding()
	 * @generated
	 */
	EAttribute getAtlasBinding_RefreshIntervalMs();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker <em>Mqtt Broker</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mqtt Broker</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker
	 * @generated
	 */
	EClass getMqttBroker();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getId()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_Id();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getProtocol <em>Protocol</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Protocol</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getProtocol()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_Protocol();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getHost <em>Host</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Host</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getHost()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_Host();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getPort <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Port</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getPort()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_Port();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getUser <em>User</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>User</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getUser()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_User();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getPasswordVariable <em>Password Variable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Password Variable</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getPasswordVariable()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_PasswordVariable();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getTopics <em>Topics</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Topics</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.MqttBroker#getTopics()
	 * @see #getMqttBroker()
	 * @generated
	 */
	EAttribute getMqttBroker_Topics();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel <em>Ingest Channel</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ingest Channel</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel
	 * @generated
	 */
	EClass getIngestChannel();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getName()
	 * @see #getIngestChannel()
	 * @generated
	 */
	EAttribute getIngestChannel_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getTransport <em>Transport</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Transport</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getTransport()
	 * @see #getIngestChannel()
	 * @generated
	 */
	EAttribute getIngestChannel_Transport();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getFormat <em>Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Format</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getFormat()
	 * @see #getIngestChannel()
	 * @generated
	 */
	EAttribute getIngestChannel_Format();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getBrokerId <em>Broker Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Broker Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getBrokerId()
	 * @see #getIngestChannel()
	 * @generated
	 */
	EAttribute getIngestChannel_BrokerId();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getTopics <em>Topics</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Topics</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getTopics()
	 * @see #getIngestChannel()
	 * @generated
	 */
	EAttribute getIngestChannel_Topics();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getCodecTypeMapId <em>Codec Type Map Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Codec Type Map Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.IngestChannel#getCodecTypeMapId()
	 * @see #getIngestChannel()
	 * @generated
	 */
	EAttribute getIngestChannel_CodecTypeMapId();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig <em>History Config</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>History Config</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig
	 * @generated
	 */
	EClass getHistoryConfig();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getProviderName <em>Provider Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Provider Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getProviderName()
	 * @see #getHistoryConfig()
	 * @generated
	 */
	EAttribute getHistoryConfig_ProviderName();

	/**
	 * Returns the meta object for the containment reference '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getStorage <em>Storage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Storage</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getStorage()
	 * @see #getHistoryConfig()
	 * @generated
	 */
	EReference getHistoryConfig_Storage();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getFilters <em>Filters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Filters</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getFilters()
	 * @see #getHistoryConfig()
	 * @generated
	 */
	EReference getHistoryConfig_Filters();

	/**
	 * Returns the meta object for the containment reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getHousekeeping <em>Housekeeping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Housekeeping</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryConfig#getHousekeeping()
	 * @see #getHistoryConfig()
	 * @generated
	 */
	EReference getHistoryConfig_Housekeeping();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage <em>History Storage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>History Storage</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage
	 * @generated
	 */
	EClass getHistoryStorage();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage#getMaxPageSize <em>Max Page Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Page Size</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage#getMaxPageSize()
	 * @see #getHistoryStorage()
	 * @generated
	 */
	EAttribute getHistoryStorage_MaxPageSize();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage#getIncludeResources <em>Include Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Include Resources</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage#getIncludeResources()
	 * @see #getHistoryStorage()
	 * @generated
	 */
	EAttribute getHistoryStorage_IncludeResources();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage#getExcludeResources <em>Exclude Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Exclude Resources</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistoryStorage#getExcludeResources()
	 * @see #getHistoryStorage()
	 * @generated
	 */
	EAttribute getHistoryStorage_ExcludeResources();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage <em>Timescale Storage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timescale Storage</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage
	 * @generated
	 */
	EClass getTimescaleStorage();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getUrl <em>Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Url</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getUrl()
	 * @see #getTimescaleStorage()
	 * @generated
	 */
	EAttribute getTimescaleStorage_Url();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getHost <em>Host</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Host</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getHost()
	 * @see #getTimescaleStorage()
	 * @generated
	 */
	EAttribute getTimescaleStorage_Host();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getPort <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Port</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getPort()
	 * @see #getTimescaleStorage()
	 * @generated
	 */
	EAttribute getTimescaleStorage_Port();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getDatabase <em>Database</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Database</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getDatabase()
	 * @see #getTimescaleStorage()
	 * @generated
	 */
	EAttribute getTimescaleStorage_Database();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getUser <em>User</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>User</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getUser()
	 * @see #getTimescaleStorage()
	 * @generated
	 */
	EAttribute getTimescaleStorage_User();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getPasswordVariable <em>Password Variable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Password Variable</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.TimescaleStorage#getPasswordVariable()
	 * @see #getTimescaleStorage()
	 * @generated
	 */
	EAttribute getTimescaleStorage_PasswordVariable();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.InMemoryStorage <em>In Memory Storage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>In Memory Storage</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.InMemoryStorage
	 * @generated
	 */
	EClass getInMemoryStorage();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.InMemoryStorage#getMaxValuesPerResource <em>Max Values Per Resource</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Values Per Resource</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.InMemoryStorage#getMaxValuesPerResource()
	 * @see #getInMemoryStorage()
	 * @generated
	 */
	EAttribute getInMemoryStorage_MaxValuesPerResource();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter <em>Historization Filter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Historization Filter</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter
	 * @generated
	 */
	EClass getHistorizationFilter();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getName()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_Name();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getTargets <em>Targets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Targets</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getTargets()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_Targets();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getIncludeResources <em>Include Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Include Resources</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getIncludeResources()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_IncludeResources();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getExcludeResources <em>Exclude Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Exclude Resources</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getExcludeResources()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_ExcludeResources();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeMode <em>Change Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Change Mode</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeMode()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_ChangeMode();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeThreshold <em>Change Threshold</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Change Threshold</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeThreshold()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_ChangeThreshold();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeThresholdPercent <em>Change Threshold Percent</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Change Threshold Percent</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeThresholdPercent()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_ChangeThresholdPercent();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeMaxInterval <em>Change Max Interval</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Change Max Interval</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HistorizationFilter#getChangeMaxInterval()
	 * @see #getHistorizationFilter()
	 * @generated
	 */
	EAttribute getHistorizationFilter_ChangeMaxInterval();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy <em>Housekeeping Policy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Housekeeping Policy</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy
	 * @generated
	 */
	EClass getHousekeepingPolicy();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getName()
	 * @see #getHousekeepingPolicy()
	 * @generated
	 */
	EAttribute getHousekeepingPolicy_Name();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getTargets <em>Targets</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Targets</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getTargets()
	 * @see #getHousekeepingPolicy()
	 * @generated
	 */
	EAttribute getHousekeepingPolicy_Targets();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getRetentionPeriod <em>Retention Period</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Retention Period</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getRetentionPeriod()
	 * @see #getHousekeepingPolicy()
	 * @generated
	 */
	EAttribute getHousekeepingPolicy_RetentionPeriod();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getKeepCount <em>Keep Count</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Keep Count</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getKeepCount()
	 * @see #getHousekeepingPolicy()
	 * @generated
	 */
	EAttribute getHousekeepingPolicy_KeepCount();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getMaxDelete <em>Max Delete</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Delete</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getMaxDelete()
	 * @see #getHousekeepingPolicy()
	 * @generated
	 */
	EAttribute getHousekeepingPolicy_MaxDelete();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getSchedulePeriod <em>Schedule Period</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Schedule Period</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.HousekeepingPolicy#getSchedulePeriod()
	 * @see #getHousekeepingPolicy()
	 * @generated
	 */
	EAttribute getHousekeepingPolicy_SchedulePeriod();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig <em>Inference Config</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Inference Config</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig
	 * @generated
	 */
	EClass getInferenceConfig();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig#isSamplingEnabled <em>Sampling Enabled</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Sampling Enabled</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig#isSamplingEnabled()
	 * @see #getInferenceConfig()
	 * @generated
	 */
	EAttribute getInferenceConfig_SamplingEnabled();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig#getNamespace <em>Namespace</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Namespace</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig#getNamespace()
	 * @see #getInferenceConfig()
	 * @generated
	 */
	EAttribute getInferenceConfig_Namespace();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig#getMaxRunsPerInterval <em>Max Runs Per Interval</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Runs Per Interval</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.InferenceConfig#getMaxRunsPerInterval()
	 * @see #getInferenceConfig()
	 * @generated
	 */
	EAttribute getInferenceConfig_MaxRunsPerInterval();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication <em>Dcat Publication</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Dcat Publication</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication
	 * @generated
	 */
	EClass getDcatPublication();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getId()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Id();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getCatalog <em>Catalog</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Catalog</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getCatalog()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Catalog();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPortal <em>Portal</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Portal</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPortal()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Portal();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getIdentifier <em>Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Identifier</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getIdentifier()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Identifier();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getTitle <em>Title</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Title</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getTitle()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Title();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getDescription()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Description();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLanguage <em>Language</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Language</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLanguage()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Language();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getKeywords <em>Keywords</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Keywords</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getKeywords()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Keywords();

	/**
	 * Returns the meta object for the attribute list '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getThemes <em>Themes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Themes</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getThemes()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_Themes();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherName <em>Publisher Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Publisher Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherName()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_PublisherName();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherUri <em>Publisher Uri</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Publisher Uri</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getPublisherUri()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_PublisherUri();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderName <em>Rights Holder Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rights Holder Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderName()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_RightsHolderName();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderUri <em>Rights Holder Uri</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Rights Holder Uri</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getRightsHolderUri()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_RightsHolderUri();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactName <em>Contact Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Contact Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactName()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_ContactName();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactEmail <em>Contact Email</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Contact Email</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactEmail()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_ContactEmail();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactUrl <em>Contact Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Contact Url</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getContactUrl()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_ContactUrl();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLicenseUri <em>License Uri</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>License Uri</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.DcatPublication#getLicenseUri()
	 * @see #getDcatPublication()
	 * @generated
	 */
	EAttribute getDcatPublication_LicenseUri();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface <em>Northbound Interface</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Northbound Interface</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface
	 * @generated
	 */
	EClass getNorthboundInterface();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getId()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EAttribute getNorthboundInterface_Id();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getName()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EAttribute getNorthboundInterface_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getDescription()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EAttribute getNorthboundInterface_Description();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getKind <em>Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Kind</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getKind()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EAttribute getNorthboundInterface_Kind();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointUrl <em>Endpoint Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Endpoint Url</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointUrl()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EAttribute getNorthboundInterface_EndpointUrl();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointDescriptionUrl <em>Endpoint Description Url</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Endpoint Description Url</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getEndpointDescriptionUrl()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EAttribute getNorthboundInterface_EndpointDescriptionUrl();

	/**
	 * Returns the meta object for the reference '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getPublication <em>Publication</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Publication</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterface#getPublication()
	 * @see #getNorthboundInterface()
	 * @generated
	 */
	EReference getNorthboundInterface_Publication();

	/**
	 * Returns the meta object for class '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset <em>Published Dataset</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Published Dataset</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset
	 * @generated
	 */
	EClass getPublishedDataset();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getId()
	 * @see #getPublishedDataset()
	 * @generated
	 */
	EAttribute getPublishedDataset_Id();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getName()
	 * @see #getPublishedDataset()
	 * @generated
	 */
	EAttribute getPublishedDataset_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getDescription()
	 * @see #getPublishedDataset()
	 * @generated
	 */
	EAttribute getPublishedDataset_Description();

	/**
	 * Returns the meta object for the attribute '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getAccessPath <em>Access Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Access Path</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getAccessPath()
	 * @see #getPublishedDataset()
	 * @generated
	 */
	EAttribute getPublishedDataset_AccessPath();

	/**
	 * Returns the meta object for the reference list '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getServedBy <em>Served By</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Served By</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getServedBy()
	 * @see #getPublishedDataset()
	 * @generated
	 */
	EReference getPublishedDataset_ServedBy();

	/**
	 * Returns the meta object for the reference '{@link org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getPublication <em>Publication</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Publication</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PublishedDataset#getPublication()
	 * @see #getPublishedDataset()
	 * @generated
	 */
	EReference getPublishedDataset_Publication();

	/**
	 * Returns the meta object for enum '{@link org.eclipse.fennec.event.atlas.model.deployment.PrefetchMode <em>Prefetch Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Prefetch Mode</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PrefetchMode
	 * @generated
	 */
	EEnum getPrefetchMode();

	/**
	 * Returns the meta object for enum '{@link org.eclipse.fennec.event.atlas.model.deployment.ChannelTransport <em>Channel Transport</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Channel Transport</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.ChannelTransport
	 * @generated
	 */
	EEnum getChannelTransport();

	/**
	 * Returns the meta object for enum '{@link org.eclipse.fennec.event.atlas.model.deployment.PayloadFormat <em>Payload Format</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Payload Format</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.PayloadFormat
	 * @generated
	 */
	EEnum getPayloadFormat();

	/**
	 * Returns the meta object for enum '{@link org.eclipse.fennec.event.atlas.model.deployment.ChangeMode <em>Change Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Change Mode</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.ChangeMode
	 * @generated
	 */
	EEnum getChangeMode();

	/**
	 * Returns the meta object for enum '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind <em>Northbound Interface Kind</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Northbound Interface Kind</em>'.
	 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind
	 * @generated
	 */
	EEnum getNorthboundInterfaceKind();

	/**
	 * Returns the meta object for data type '{@link java.lang.String <em>EDuration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
     * <!-- begin-model-doc -->
     * An ISO-8601 duration literal: P30D, PT15M, PT24H, P1DT2H30M.
     * 
     * Days, hours, minutes and seconds are accepted; weeks, months and years are not. A literal that cannot be parsed is reported as a refusal and the filter or policy carrying it is skipped.
     * <!-- end-model-doc -->
	 * @return the meta object for data type '<em>EDuration</em>'.
	 * @see java.lang.String
	 * @model instanceClass="java.lang.String"
	 * @generated
	 */
	EDataType getEDuration();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	DeploymentFactory getDeploymentFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.EventAtlasDeploymentImpl <em>Event Atlas Deployment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.EventAtlasDeploymentImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getEventAtlasDeployment()
		 * @generated
		 */
		EClass EVENT_ATLAS_DEPLOYMENT = eINSTANCE.getEventAtlasDeployment();

		/**
		 * The meta object literal for the '<em><b>Deployment Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENT_ATLAS_DEPLOYMENT__DEPLOYMENT_ID = eINSTANCE.getEventAtlasDeployment_DeploymentId();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVENT_ATLAS_DEPLOYMENT__DESCRIPTION = eINSTANCE.getEventAtlasDeployment_Description();

		/**
		 * The meta object literal for the '<em><b>Http</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__HTTP = eINSTANCE.getEventAtlasDeployment_Http();

		/**
		 * The meta object literal for the '<em><b>Atlas</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__ATLAS = eINSTANCE.getEventAtlasDeployment_Atlas();

		/**
		 * The meta object literal for the '<em><b>Brokers</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__BROKERS = eINSTANCE.getEventAtlasDeployment_Brokers();

		/**
		 * The meta object literal for the '<em><b>Channels</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__CHANNELS = eINSTANCE.getEventAtlasDeployment_Channels();

		/**
		 * The meta object literal for the '<em><b>History</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__HISTORY = eINSTANCE.getEventAtlasDeployment_History();

		/**
		 * The meta object literal for the '<em><b>Inference</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__INFERENCE = eINSTANCE.getEventAtlasDeployment_Inference();

		/**
		 * The meta object literal for the '<em><b>Publications</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__PUBLICATIONS = eINSTANCE.getEventAtlasDeployment_Publications();

		/**
		 * The meta object literal for the '<em><b>Interfaces</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__INTERFACES = eINSTANCE.getEventAtlasDeployment_Interfaces();

		/**
		 * The meta object literal for the '<em><b>Datasets</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVENT_ATLAS_DEPLOYMENT__DATASETS = eINSTANCE.getEventAtlasDeployment_Datasets();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HttpEndpointImpl <em>Http Endpoint</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HttpEndpointImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHttpEndpoint()
		 * @generated
		 */
		EClass HTTP_ENDPOINT = eINSTANCE.getHttpEndpoint();

		/**
		 * The meta object literal for the '<em><b>Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HTTP_ENDPOINT__PORT = eINSTANCE.getHttpEndpoint_Port();

		/**
		 * The meta object literal for the '<em><b>Host</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HTTP_ENDPOINT__HOST = eINSTANCE.getHttpEndpoint_Host();

		/**
		 * The meta object literal for the '<em><b>Context Path</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HTTP_ENDPOINT__CONTEXT_PATH = eINSTANCE.getHttpEndpoint_ContextPath();

		/**
		 * The meta object literal for the '<em><b>Rest Path</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HTTP_ENDPOINT__REST_PATH = eINSTANCE.getHttpEndpoint_RestPath();

		/**
		 * The meta object literal for the '<em><b>Whiteboard Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HTTP_ENDPOINT__WHITEBOARD_NAME = eINSTANCE.getHttpEndpoint_WhiteboardName();

		/**
		 * The meta object literal for the '<em><b>Allow Anonymous</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HTTP_ENDPOINT__ALLOW_ANONYMOUS = eINSTANCE.getHttpEndpoint_AllowAnonymous();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.AtlasBindingImpl <em>Atlas Binding</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.AtlasBindingImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getAtlasBinding()
		 * @generated
		 */
		EClass ATLAS_BINDING = eINSTANCE.getAtlasBinding();

		/**
		 * The meta object literal for the '<em><b>Base Uri</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__BASE_URI = eINSTANCE.getAtlasBinding_BaseUri();

		/**
		 * The meta object literal for the '<em><b>Scope</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__SCOPE = eINSTANCE.getAtlasBinding_Scope();

		/**
		 * The meta object literal for the '<em><b>Stage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__STAGE = eINSTANCE.getAtlasBinding_Stage();

		/**
		 * The meta object literal for the '<em><b>Mapping Registries</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__MAPPING_REGISTRIES = eINSTANCE.getAtlasBinding_MappingRegistries();

		/**
		 * The meta object literal for the '<em><b>Prefetch Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__PREFETCH_MODE = eINSTANCE.getAtlasBinding_PrefetchMode();

		/**
		 * The meta object literal for the '<em><b>Required Ns Uris</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__REQUIRED_NS_URIS = eINSTANCE.getAtlasBinding_RequiredNsUris();

		/**
		 * The meta object literal for the '<em><b>Drift Check Interval Ms</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__DRIFT_CHECK_INTERVAL_MS = eINSTANCE.getAtlasBinding_DriftCheckIntervalMs();

		/**
		 * The meta object literal for the '<em><b>Refresh Interval Ms</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ATLAS_BINDING__REFRESH_INTERVAL_MS = eINSTANCE.getAtlasBinding_RefreshIntervalMs();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.MqttBrokerImpl <em>Mqtt Broker</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.MqttBrokerImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getMqttBroker()
		 * @generated
		 */
		EClass MQTT_BROKER = eINSTANCE.getMqttBroker();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__ID = eINSTANCE.getMqttBroker_Id();

		/**
		 * The meta object literal for the '<em><b>Protocol</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__PROTOCOL = eINSTANCE.getMqttBroker_Protocol();

		/**
		 * The meta object literal for the '<em><b>Host</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__HOST = eINSTANCE.getMqttBroker_Host();

		/**
		 * The meta object literal for the '<em><b>Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__PORT = eINSTANCE.getMqttBroker_Port();

		/**
		 * The meta object literal for the '<em><b>User</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__USER = eINSTANCE.getMqttBroker_User();

		/**
		 * The meta object literal for the '<em><b>Password Variable</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__PASSWORD_VARIABLE = eINSTANCE.getMqttBroker_PasswordVariable();

		/**
		 * The meta object literal for the '<em><b>Topics</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MQTT_BROKER__TOPICS = eINSTANCE.getMqttBroker_Topics();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.IngestChannelImpl <em>Ingest Channel</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.IngestChannelImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getIngestChannel()
		 * @generated
		 */
		EClass INGEST_CHANNEL = eINSTANCE.getIngestChannel();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGEST_CHANNEL__NAME = eINSTANCE.getIngestChannel_Name();

		/**
		 * The meta object literal for the '<em><b>Transport</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGEST_CHANNEL__TRANSPORT = eINSTANCE.getIngestChannel_Transport();

		/**
		 * The meta object literal for the '<em><b>Format</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGEST_CHANNEL__FORMAT = eINSTANCE.getIngestChannel_Format();

		/**
		 * The meta object literal for the '<em><b>Broker Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGEST_CHANNEL__BROKER_ID = eINSTANCE.getIngestChannel_BrokerId();

		/**
		 * The meta object literal for the '<em><b>Topics</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGEST_CHANNEL__TOPICS = eINSTANCE.getIngestChannel_Topics();

		/**
		 * The meta object literal for the '<em><b>Codec Type Map Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGEST_CHANNEL__CODEC_TYPE_MAP_ID = eINSTANCE.getIngestChannel_CodecTypeMapId();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryConfigImpl <em>History Config</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryConfigImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHistoryConfig()
		 * @generated
		 */
		EClass HISTORY_CONFIG = eINSTANCE.getHistoryConfig();

		/**
		 * The meta object literal for the '<em><b>Provider Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORY_CONFIG__PROVIDER_NAME = eINSTANCE.getHistoryConfig_ProviderName();

		/**
		 * The meta object literal for the '<em><b>Storage</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HISTORY_CONFIG__STORAGE = eINSTANCE.getHistoryConfig_Storage();

		/**
		 * The meta object literal for the '<em><b>Filters</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HISTORY_CONFIG__FILTERS = eINSTANCE.getHistoryConfig_Filters();

		/**
		 * The meta object literal for the '<em><b>Housekeeping</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference HISTORY_CONFIG__HOUSEKEEPING = eINSTANCE.getHistoryConfig_Housekeeping();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryStorageImpl <em>History Storage</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HistoryStorageImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHistoryStorage()
		 * @generated
		 */
		EClass HISTORY_STORAGE = eINSTANCE.getHistoryStorage();

		/**
		 * The meta object literal for the '<em><b>Max Page Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORY_STORAGE__MAX_PAGE_SIZE = eINSTANCE.getHistoryStorage_MaxPageSize();

		/**
		 * The meta object literal for the '<em><b>Include Resources</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORY_STORAGE__INCLUDE_RESOURCES = eINSTANCE.getHistoryStorage_IncludeResources();

		/**
		 * The meta object literal for the '<em><b>Exclude Resources</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORY_STORAGE__EXCLUDE_RESOURCES = eINSTANCE.getHistoryStorage_ExcludeResources();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.TimescaleStorageImpl <em>Timescale Storage</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.TimescaleStorageImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getTimescaleStorage()
		 * @generated
		 */
		EClass TIMESCALE_STORAGE = eINSTANCE.getTimescaleStorage();

		/**
		 * The meta object literal for the '<em><b>Url</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMESCALE_STORAGE__URL = eINSTANCE.getTimescaleStorage_Url();

		/**
		 * The meta object literal for the '<em><b>Host</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMESCALE_STORAGE__HOST = eINSTANCE.getTimescaleStorage_Host();

		/**
		 * The meta object literal for the '<em><b>Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMESCALE_STORAGE__PORT = eINSTANCE.getTimescaleStorage_Port();

		/**
		 * The meta object literal for the '<em><b>Database</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMESCALE_STORAGE__DATABASE = eINSTANCE.getTimescaleStorage_Database();

		/**
		 * The meta object literal for the '<em><b>User</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMESCALE_STORAGE__USER = eINSTANCE.getTimescaleStorage_User();

		/**
		 * The meta object literal for the '<em><b>Password Variable</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMESCALE_STORAGE__PASSWORD_VARIABLE = eINSTANCE.getTimescaleStorage_PasswordVariable();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.InMemoryStorageImpl <em>In Memory Storage</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.InMemoryStorageImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getInMemoryStorage()
		 * @generated
		 */
		EClass IN_MEMORY_STORAGE = eINSTANCE.getInMemoryStorage();

		/**
		 * The meta object literal for the '<em><b>Max Values Per Resource</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute IN_MEMORY_STORAGE__MAX_VALUES_PER_RESOURCE = eINSTANCE.getInMemoryStorage_MaxValuesPerResource();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HistorizationFilterImpl <em>Historization Filter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HistorizationFilterImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHistorizationFilter()
		 * @generated
		 */
		EClass HISTORIZATION_FILTER = eINSTANCE.getHistorizationFilter();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__NAME = eINSTANCE.getHistorizationFilter_Name();

		/**
		 * The meta object literal for the '<em><b>Targets</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__TARGETS = eINSTANCE.getHistorizationFilter_Targets();

		/**
		 * The meta object literal for the '<em><b>Include Resources</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__INCLUDE_RESOURCES = eINSTANCE.getHistorizationFilter_IncludeResources();

		/**
		 * The meta object literal for the '<em><b>Exclude Resources</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__EXCLUDE_RESOURCES = eINSTANCE.getHistorizationFilter_ExcludeResources();

		/**
		 * The meta object literal for the '<em><b>Change Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__CHANGE_MODE = eINSTANCE.getHistorizationFilter_ChangeMode();

		/**
		 * The meta object literal for the '<em><b>Change Threshold</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__CHANGE_THRESHOLD = eINSTANCE.getHistorizationFilter_ChangeThreshold();

		/**
		 * The meta object literal for the '<em><b>Change Threshold Percent</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__CHANGE_THRESHOLD_PERCENT = eINSTANCE.getHistorizationFilter_ChangeThresholdPercent();

		/**
		 * The meta object literal for the '<em><b>Change Max Interval</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTORIZATION_FILTER__CHANGE_MAX_INTERVAL = eINSTANCE.getHistorizationFilter_ChangeMaxInterval();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.HousekeepingPolicyImpl <em>Housekeeping Policy</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.HousekeepingPolicyImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getHousekeepingPolicy()
		 * @generated
		 */
		EClass HOUSEKEEPING_POLICY = eINSTANCE.getHousekeepingPolicy();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HOUSEKEEPING_POLICY__NAME = eINSTANCE.getHousekeepingPolicy_Name();

		/**
		 * The meta object literal for the '<em><b>Targets</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HOUSEKEEPING_POLICY__TARGETS = eINSTANCE.getHousekeepingPolicy_Targets();

		/**
		 * The meta object literal for the '<em><b>Retention Period</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HOUSEKEEPING_POLICY__RETENTION_PERIOD = eINSTANCE.getHousekeepingPolicy_RetentionPeriod();

		/**
		 * The meta object literal for the '<em><b>Keep Count</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HOUSEKEEPING_POLICY__KEEP_COUNT = eINSTANCE.getHousekeepingPolicy_KeepCount();

		/**
		 * The meta object literal for the '<em><b>Max Delete</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HOUSEKEEPING_POLICY__MAX_DELETE = eINSTANCE.getHousekeepingPolicy_MaxDelete();

		/**
		 * The meta object literal for the '<em><b>Schedule Period</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HOUSEKEEPING_POLICY__SCHEDULE_PERIOD = eINSTANCE.getHousekeepingPolicy_SchedulePeriod();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.InferenceConfigImpl <em>Inference Config</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.InferenceConfigImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getInferenceConfig()
		 * @generated
		 */
		EClass INFERENCE_CONFIG = eINSTANCE.getInferenceConfig();

		/**
		 * The meta object literal for the '<em><b>Sampling Enabled</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INFERENCE_CONFIG__SAMPLING_ENABLED = eINSTANCE.getInferenceConfig_SamplingEnabled();

		/**
		 * The meta object literal for the '<em><b>Namespace</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INFERENCE_CONFIG__NAMESPACE = eINSTANCE.getInferenceConfig_Namespace();

		/**
		 * The meta object literal for the '<em><b>Max Runs Per Interval</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INFERENCE_CONFIG__MAX_RUNS_PER_INTERVAL = eINSTANCE.getInferenceConfig_MaxRunsPerInterval();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.DcatPublicationImpl <em>Dcat Publication</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DcatPublicationImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getDcatPublication()
		 * @generated
		 */
		EClass DCAT_PUBLICATION = eINSTANCE.getDcatPublication();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__ID = eINSTANCE.getDcatPublication_Id();

		/**
		 * The meta object literal for the '<em><b>Catalog</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__CATALOG = eINSTANCE.getDcatPublication_Catalog();

		/**
		 * The meta object literal for the '<em><b>Portal</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__PORTAL = eINSTANCE.getDcatPublication_Portal();

		/**
		 * The meta object literal for the '<em><b>Identifier</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__IDENTIFIER = eINSTANCE.getDcatPublication_Identifier();

		/**
		 * The meta object literal for the '<em><b>Title</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__TITLE = eINSTANCE.getDcatPublication_Title();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__DESCRIPTION = eINSTANCE.getDcatPublication_Description();

		/**
		 * The meta object literal for the '<em><b>Language</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__LANGUAGE = eINSTANCE.getDcatPublication_Language();

		/**
		 * The meta object literal for the '<em><b>Keywords</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__KEYWORDS = eINSTANCE.getDcatPublication_Keywords();

		/**
		 * The meta object literal for the '<em><b>Themes</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__THEMES = eINSTANCE.getDcatPublication_Themes();

		/**
		 * The meta object literal for the '<em><b>Publisher Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__PUBLISHER_NAME = eINSTANCE.getDcatPublication_PublisherName();

		/**
		 * The meta object literal for the '<em><b>Publisher Uri</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__PUBLISHER_URI = eINSTANCE.getDcatPublication_PublisherUri();

		/**
		 * The meta object literal for the '<em><b>Rights Holder Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__RIGHTS_HOLDER_NAME = eINSTANCE.getDcatPublication_RightsHolderName();

		/**
		 * The meta object literal for the '<em><b>Rights Holder Uri</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__RIGHTS_HOLDER_URI = eINSTANCE.getDcatPublication_RightsHolderUri();

		/**
		 * The meta object literal for the '<em><b>Contact Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__CONTACT_NAME = eINSTANCE.getDcatPublication_ContactName();

		/**
		 * The meta object literal for the '<em><b>Contact Email</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__CONTACT_EMAIL = eINSTANCE.getDcatPublication_ContactEmail();

		/**
		 * The meta object literal for the '<em><b>Contact Url</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__CONTACT_URL = eINSTANCE.getDcatPublication_ContactUrl();

		/**
		 * The meta object literal for the '<em><b>License Uri</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DCAT_PUBLICATION__LICENSE_URI = eINSTANCE.getDcatPublication_LicenseUri();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl <em>Northbound Interface</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.NorthboundInterfaceImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getNorthboundInterface()
		 * @generated
		 */
		EClass NORTHBOUND_INTERFACE = eINSTANCE.getNorthboundInterface();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NORTHBOUND_INTERFACE__ID = eINSTANCE.getNorthboundInterface_Id();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NORTHBOUND_INTERFACE__NAME = eINSTANCE.getNorthboundInterface_Name();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NORTHBOUND_INTERFACE__DESCRIPTION = eINSTANCE.getNorthboundInterface_Description();

		/**
		 * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NORTHBOUND_INTERFACE__KIND = eINSTANCE.getNorthboundInterface_Kind();

		/**
		 * The meta object literal for the '<em><b>Endpoint Url</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NORTHBOUND_INTERFACE__ENDPOINT_URL = eINSTANCE.getNorthboundInterface_EndpointUrl();

		/**
		 * The meta object literal for the '<em><b>Endpoint Description Url</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NORTHBOUND_INTERFACE__ENDPOINT_DESCRIPTION_URL = eINSTANCE.getNorthboundInterface_EndpointDescriptionUrl();

		/**
		 * The meta object literal for the '<em><b>Publication</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NORTHBOUND_INTERFACE__PUBLICATION = eINSTANCE.getNorthboundInterface_Publication();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl <em>Published Dataset</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.PublishedDatasetImpl
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getPublishedDataset()
		 * @generated
		 */
		EClass PUBLISHED_DATASET = eINSTANCE.getPublishedDataset();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PUBLISHED_DATASET__ID = eINSTANCE.getPublishedDataset_Id();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PUBLISHED_DATASET__NAME = eINSTANCE.getPublishedDataset_Name();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PUBLISHED_DATASET__DESCRIPTION = eINSTANCE.getPublishedDataset_Description();

		/**
		 * The meta object literal for the '<em><b>Access Path</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PUBLISHED_DATASET__ACCESS_PATH = eINSTANCE.getPublishedDataset_AccessPath();

		/**
		 * The meta object literal for the '<em><b>Served By</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PUBLISHED_DATASET__SERVED_BY = eINSTANCE.getPublishedDataset_ServedBy();

		/**
		 * The meta object literal for the '<em><b>Publication</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PUBLISHED_DATASET__PUBLICATION = eINSTANCE.getPublishedDataset_Publication();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.PrefetchMode <em>Prefetch Mode</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.PrefetchMode
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getPrefetchMode()
		 * @generated
		 */
		EEnum PREFETCH_MODE = eINSTANCE.getPrefetchMode();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.ChannelTransport <em>Channel Transport</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.ChannelTransport
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getChannelTransport()
		 * @generated
		 */
		EEnum CHANNEL_TRANSPORT = eINSTANCE.getChannelTransport();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.PayloadFormat <em>Payload Format</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.PayloadFormat
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getPayloadFormat()
		 * @generated
		 */
		EEnum PAYLOAD_FORMAT = eINSTANCE.getPayloadFormat();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.ChangeMode <em>Change Mode</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.ChangeMode
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getChangeMode()
		 * @generated
		 */
		EEnum CHANGE_MODE = eINSTANCE.getChangeMode();

		/**
		 * The meta object literal for the '{@link org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind <em>Northbound Interface Kind</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.eclipse.fennec.event.atlas.model.deployment.NorthboundInterfaceKind
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getNorthboundInterfaceKind()
		 * @generated
		 */
		EEnum NORTHBOUND_INTERFACE_KIND = eINSTANCE.getNorthboundInterfaceKind();

		/**
		 * The meta object literal for the '<em>EDuration</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.lang.String
		 * @see org.eclipse.fennec.event.atlas.model.deployment.impl.DeploymentPackageImpl#getEDuration()
		 * @generated
		 */
		EDataType EDURATION = eINSTANCE.getEDuration();

	}

} //DeploymentPackage
