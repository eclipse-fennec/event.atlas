# Event Atlas mapping runtime image

Self-contained SensiNact mapping runtime: the mapping engine, the SensiNact gateway, its
northbound REST API, the SensorThings v1.1 REST gateway and the SensorThings MQTT broker.
Provider mappings and mapping profiles are read as XMI files from directories inside the
container; a Model Atlas can additionally feed mappings in over REST (off by default —
the client is wired but points at a placeholder URI, see the environment table).

Published by CI as `docker.io/eclipsefennec/event.atlas` and
`ghcr.io/eclipse-fennec/event.atlas` (tags: `snapshot` / `latest` plus the bundle
version); see the `container` job in `.github/workflows/snapshot.yml` and `release.yml`, which calls
`reusable-container.yml` in `eclipse-fennec/.github`.

## Content layout

The build context expects a `content/` directory (git-ignored, staged by CI or by the
manual steps below):

```
content/eventatlas.runtime_docker.jar   bnd-exported executable runtime
content/runtime/mappings/               ProviderMapping XMIs (key.feature: mid)
content/runtime/profiles/               MappingProfile XMIs (key.feature: profileId)
content/runtime/deployment/             EventAtlasDeployment XMIs (key.feature: deploymentId)
```

## Ports

| Port | What |
|---|---|
| 8080 | HTTP — everything REST, under the `event/` context path |
| 1883 | SensorThings MQTT broker, plain TCP |
| 8885 | SensorThings MQTT broker, WebSocket |
| 8883 / 8886 | MQTT over TLS / WebSocket over TLS — **only bound when a keystore is configured** |

The MQTT broker is Moquette, embedded in the `…northbound.sensorthings.mqtt` bundle (that
is what pulls netty into the runtime). It writes a `.moquette_uuid` marker into the process
working directory.

## HTTP endpoints

One Felix HTTP whiteboard instance serves context path `event/`, and one Jersey
(Jakarta-RS) whiteboard is mounted at `rest` inside it, so every REST base starts with
`/event/rest`:

| URL | What |
|---|---|
| `/event/rest/sensinact` | SensiNact northbound REST API (anonymous access allowed) |
| `/event/rest/v1.1` | SensorThings v1.1 REST gateway |
| `/event/rest/ingest/{channel}` | `POST` a payload into the twin (the REST southbound adapter) |
| `/event/rest` | the whiteboard root — **not** an endpoint; answers 500, see below |

See [Payload formats](#payload-formats) for what a channel may post.

The framework's default HTTP service is switched off (`org.osgi.service.http.port=-1` in
the bndrun) so that the named whiteboard from `sensinact.json` is the only one binding
8080. Changing the context path, the port or the Jersey path means editing that file, not
the bndrun.

> **The SensorThings gateway owns the whiteboard root.** Its Jakarta-RS application
> declares no application base, so it is mounted at `/event/rest` and its resources carry
> `@Path("/v1.1/…")` themselves. Consequence: any path under `/event/rest` that no other
> application claims — the bare root included — becomes a SensorThings 404 whose
> `ErrorResponse` has no `MessageBodyWriter`, and surfaces as **HTTP 500 "Request failed."**
> instead of a 404. Nothing is broken when you see that; you are off-endpoint.
>
> This is also why the ingest endpoint has an application of its own
> (`PayloadIngestApplication`, base `ingest`, config pid `event.atlas.southbound.rest`): a
> Jakarta-RS resource with no `osgi.jakartars.application.select` joins the whiteboard's
> default application, which the SensorThings application shadows — so it would never be
> invoked. Any further REST resource added to this runtime needs the same treatment.

## Payload formats

Both southbound adapters accept **XMI** and **JSON**, and both formats go through the same
`PayloadIngest`: the format selects an EMF resource factory by file extension, the payload is
deserialized into EObjects and pushed into the twin. The MQTT side picks the format per channel
(`_XMI_TOPICS` / `_JSON_TOPICS`), the REST side from the request's `Content-Type`.

**JSON needs a codec bundle.** The runtime carries `org.eclipse.fennec.codec` (plus
`…codec.api`, `…codec.metadata` and `org.eclipse.fennec.emf.osgi.metadata`) for exactly this:
it registers the resource factory for the `json` extension. It is pinned in the bndrun's
`-runrequires`, so a runtime that could not honour a JSON channel fails to resolve rather than
starting and dropping every message. If the codec is ever missing anyway, an ingest answers
`FORMAT_UNSUPPORTED` (HTTP 501) and logs

```
no EMF resource factory is registered for extension 'json' - the runtime is missing the codec
bundle for that format (JSON needs org.eclipse.fennec.codec)
```

rather than handing the payload to EMF's wildcard factory — which is XMI, and used to fail with
the misleading `Content is not allowed in prolog` (a SAX error) instead.

A payload names its own model: the root object carries `_type` with the nsURI of its EClass
(`{"_type": "https://eclipse.org/fennec/lorawan/dragino#//DraginoLSE01Uplink", …}`), the XMI
equivalent being the root element's namespace. That model has to be resolvable in the runtime -
deployed as a bundle or reachable through the Model Atlas - or the ingest reports
`MODEL_UNKNOWN`.

## Configuration

The runtime wiring is baked into the
`org.eclipse.fennec.event.atlas.mapping.docker.config` configurator bundle. The bundle ships
five configurator resources (`-includeresource: OSGI-INF/configurator/=configs/` picks up
everything in `configs/`):

| Resource | Contents |
|---|---|
| `config.json` | the event.atlas side: file providers → EObject registries `sensinact-mappings` / `sensinact-profiles` / `event-atlas-deployment`, the Model Atlas REST client + `AtlasEObjectProvider`, and the MQTT southbound (SensiNact MQTT client + `MqttPayloadListener`) |
| `sensinact.json` | the SensiNact side: session manager `ALLOW_ALL`, the named Felix HTTP whiteboard + Jersey whiteboard, northbound REST (anonymous), SensorThings REST (`history.provider`) and the SensorThings MQTT broker ports/keystore |
| `timescale.json` | the history *storage backend*: where the twin's value updates are written, and under which provider name they are served back. The filters and retention policies around it belong to the [deployment model](#deployment-model) — see [History](#history) |
| `inference.json` | optional model inference: the sample collector, the inference service, the remote MCP endpoint, the Claude **batch** chat service and the outbound host allow-list the batch path needs — **off unless switched on**, see [Model inference](#model-inference) |
| `dcat.json` | optional DCAT publication: the address this runtime is reachable under, and the retry interval. The portal itself is **mounted**, see [DCAT publication](#dcat-publication) |

**A mounted configurator file does work, and one is used for the portal client.** The Felix
configurator reads `-Dconfigurator.initial=file:///…` here (verified 2026-12-01 against the
exported runtime jar: Felix 7.0.5, configurator 1.0.18, both a small resource and a copy of
`config.json` with its `/* … */` comments). An earlier note in this file said it failed with
"Invalid JSON"; it does not.

That pass is applied before the model bundles have registered their EPackages, which used to make
it unusable for an EObject registry provider: the provider activated too early and skipped every
XMI it read with `PackageNotFoundException`. Every `FileEObjectProvider` block now carries
`required.nsuris`, so the provider waits for those EPackages and then loads once — mounted or
baked in, both measured on 2026-12-01 against the exported jar. Mount what is deployment-specific
and carries no secret worth baking — the DCAT portal client — and leave the runtime wiring in the
bundle, where the image carries its own.

Deployment-specific values are `$[env:…]` placeholders resolved at configuration-delivery
time by `org.apache.felix.configadmin.plugin.interpolation`, so one published image serves
every environment. Every placeholder has a default — the image starts standalone.

| Variable | Default | What |
|---|---|---|
| `EVENTATLAS_ATLAS_BASE_URI` | `http://localhost:8086/atlas/rest` | Model Atlas REST base; unreachable by default, which logs a `TransportException` per drift check and is otherwise harmless |
| `EVENTATLAS_ATLAS_SCOPE` | `jena` | Atlas scope name (also used as the provider's scope target) |
| `EVENTATLAS_ATLAS_REGISTRY` | `sensinactmapping` | Atlas registry holding the mapping objects |
| `EVENTATLAS_ATLAS_DRIFT_INTERVAL_MS` | `10000` | drift check interval |
| `EVENTATLAS_ATLAS_REFRESH_INTERVAL_MS` | `60000` | full re-sync interval |
| `EVENTATLAS_MQTT_PROTOCOL` / `_HOST` / `_PORT` | `tcp` / `localhost` / `1883` | southbound broker the runtime *connects to* (not the SensorThings broker it hosts) |
| `EVENTATLAS_MQTT_USER` / `_PASSWORD` | empty | southbound broker credentials |
| `EVENTATLAS_MQTT_TOPICS` | `eventatlas/#` | comma-separated topics **subscribed at the broker** |
| `EVENTATLAS_MQTT_XMI_TOPICS` | `eventatlas/#` | which of those the **XMI** ingest channel handles |
| `EVENTATLAS_MQTT_JSON_TOPICS` | `eventatlas/json/#` | which of those the **JSON** ingest channel handles |
| `TIMESCALE_HOST` / `_PORT` / `_DB` | `localhost` / `5432` / `sensinactHistory` | the history database (see [History](#history)); with nothing listening there the history store simply stays inactive |
| `TIMESCALE_USER` / `_PWD` | `snaHistory` / empty | history database credentials |
| `TIMESCALE_PROVIDER` | `brokerHistory` | the name the history store is registered under - must match `history.provider` in `sensinact.json` |
| `TIMESCALE_MAX_PAGE_SIZE` | `10000` | largest page a single range query returns; caps memory per request, not the reachable dataset |
| `SENSORTHINGS_MQTT_PORT` / `_SECURE_PORT` | `1883` / `8883` | hosted SensorThings broker, TCP / TLS |
| `SENSORTHINGS_MQTT_WS_PORT` / `_WSS_PORT` | `8885` / `8886` | hosted SensorThings broker, WebSocket / WSS |
| `SENSORTHINGS_MQTT_KEYSTORE_FILE` / `_TYPE` | empty / `jks` | keystore for the TLS listeners; without a file the TLS ports stay closed |
| `SENSORTHINGS_MQTT_KEYSTORE_PASSWORD` / `_KEYMANAGER_PASSWORD` | empty | keystore secrets (`.`-prefixed properties, so ConfigAdmin treats them as private) |
| `EVENTATLAS_PUBLIC_BASE_URL` | empty | the address this runtime is reachable under from a catalogue's readers, e.g. `https://sensors.example.city`. Only read by [DCAT publication](#dcat-publication), and only for an interface that declares no endpoint URL of its own |
| `EVENTATLAS_DCAT_RETRY_INTERVAL_MS` | `30000` | delay before a failed portal registration is tried again |
| `EVENTATLAS_DCAT_RECLAIM_DELAY_MS` | `30000` | how long the reclaim pass waits after start for the deployment registry to settle |
| `EVENTATLAS_INFERENCE_ENABLED` | `false` | whether unknown payloads are **buffered** for inference; see [Model inference](#model-inference) |
| `INFERENCE_NAMESPACE` | empty | namespace **prefix** drafts publish beneath. Empty is the off position for the run itself |
| `METAMODEL_MCP_URL` / `_TOKEN` | empty | the metamodel MCP server, dialled **by Anthropic** — must be publicly reachable over HTTPS |
| `ANTHROPIC_API_KEY` | empty | never put this in a config file; it is interpolated from the environment |
| `INFERENCE_MODEL` | `claude-sonnet-4-6` | see the note in [Model inference](#model-inference) before raising this |
| `INFERENCE_MAX_RUNS` / `INFERENCE_TIMEOUT` | `1` / `900` | run cap per hour, and per-run timeout in seconds |
| `INFERENCE_MAX_CONTINUATIONS` / `INFERENCE_BATCH_POLL` | `2` / `20` | how often an unfinished turn is resumed, and the batch status poll interval in seconds; see [The batch path](#the-batch-path) |

### List-valued variables

`EVENTATLAS_MQTT_TOPICS`, `_XMI_TOPICS` and `_JSON_TOPICS` are comma-separated. In the baked
`config.json` each is declared `$[env:NAME;default=...;delimiter=,;type=String[]]`.

**`type=String[]` is mandatory, not decoration.** The interpolation plugin only converts a value
when the `type` directive is present, so `delimiter=,` on its own is silently ignored and the
property arrives as one comma-joined String. sensiNact passes that straight to paho, which fails
activation with:

```
java.lang.IllegalArgumentException: Invalid usage of multi-level wildcard in topic string: eventatlas/#,waterpark/#
```

Add both directives to any new list property.

### Working directory

The container's `WORKDIR` is `/opt/eventatlas/work` — a directory owned by the runtime user
(65532), deliberately **not** `/opt/eventatlas`, whose contents stay root-owned and read-only.
It has to be writable: libraries that take a default path resolve it against `user.dir`, and
paho's `MqttDefaultFilePersistence` — which sensiNact's `MqttClientHandler` gets from
`new MqttClient(uri, id)`, with no way to configure a directory — throws
`MqttException (0)` from `open()` if it cannot write there, killing the southbound MQTT client at
activation. If you override the working directory when running the image, point it at a writable
path.

## History

Without a history store the twin only ever holds each resource's *current* value: SensorThings
`Observations` return one row, and there is nothing to plot. This image therefore carries the
SensiNact history support, which since the gateway's history rework is **two** bundles:

| bundle | role |
|---|---|
| `…southbound.history.timescale-provider` | the storage *backend* - it stores and queries, nothing else |
| `…southbound.history.history-core` | the *engine* - subscribes the backend to the twin's updates, publishes the `HistoryProvider` service and the legacy ACT actions, and applies filters and retention |

Both are in the image, and both are needed: the backend on its own would silently store nothing,
because the event wiring lives in the engine now. (`history-core` exports no packages, so the
bndrun requires it by identity - a resolver would never find it on its own.) The postgres driver,
`org.osgi.service.jdbc` and the two Aries tx-control bundles come along for the database access.

Two names have to agree, and both default to `brokerHistory`: the `provider` in
`timescale.json` (what the store registers itself as) and `history.provider` in
`sensinact.json` (what the SensorThings gateway asks for). Change one, change the other -
`TIMESCALE_PROVIDER` exists so that a deployment can do it in one place. In the
[deployment model](#deployment-model) it is a single attribute, so they cannot drift apart.

The store's component is `configuration-policy=require`, so `timescale.json` is the on/off
switch. It ships in the config bundle, which means:

- **with a reachable database** the store connects on activation, creates its schema if it is not
  there yet - **one** table, `sensinact.history`, with a kind discriminator - and starts recording.
- **without one** the component fails to activate and nothing else happens - no retry storm, no
  stack traces on stdout. The runtime serves everything else exactly as before, and history
  queries stay empty. The activation failure is reported through the OSGi log service only, so
  if history stays empty when you expect data, that is the first thing to check (`scr:list` in
  the Gogo shell shows the component as unsatisfied or failed).

### What the rework changed for an operator

- **PostgreSQL is enough; TimescaleDB is an accelerator.** The extension is detected at startup:
  with it the table becomes a hypertable and aggregation uses `time_bucket`, without it the
  provider falls back to `date_bin` on plain PostgreSQL 14+. **PostGIS is no longer required** -
  GeoJSON of any type, `FeatureCollection` included, is stored losslessly as JSONB.
- **Values are no longer lossy.** Numerics keep full precision *and* their Java type; the old
  schema narrowed them to `long`/`double` on read and `toString()`-ed anything that was not a
  GeoJSON `Point`.
- **An existing database migrates itself on first start.** Rows from the old three tables are
  copied into `sensinact.history` and `numeric_data` / `text_data` / `geo_data` are renamed
  `*_migrated` - renamed, not dropped. Verify the migration, then drop them yourself. Migrated
  numeric values keep their historical read shape.
- **SensorThings paging is answered by the database.** `$top` / `$skip`, time-field `$orderby`
  and a `$filter` that reduces to time bounds (and numeric `result` comparisons) become SQL, so
  `@iot.count` and the `@iot.nextLink` chain cover the full filtered dataset.
  **One behaviour change to expect:** paginated `Observations` / `HistoricalLocations` now page
  over the whole dataset from its start, where they used to page inside a window of the newest
  values - on a large dataset the first page used to skip the beginning and the oldest rows were
  unreachable. Requests that still fall back to in-memory evaluation (`or`, functions, string
  comparisons) keep the old windowed behaviour.

### Choosing what is stored, and for how long

`exclude.resources` in `timescale.json` keeps the per-provider location resources (`observedArea`,
`viewport`) out of the table - they are state, not measurements. It and `include.resources` decide
which resources reach the backend at all, and changes to them now take effect immediately, without
restarting the database connection.

Everything finer-grained - store only on change, store only a change beyond a deadband, keep a
heartbeat value anyway, delete data older than N days, keep at most N values per resource - is
configured through the engine's two new factory PIDs, `sensinact.history.filter` and
`sensinact.history.housekeeping`. **No JSON file in this image writes them**; they belong to the
[deployment model](#deployment-model), which is why enabling them collides with nothing.

A database to try it against, and the image wired to it:

```bash
docker compose -f docker/eventatlas/docker-compose.example.yml up
```

That compose file is the whole example: a `timescale/timescaledb-ha:pg16` service with the
default database/user this config expects, and the runtime pointed at it. What lands in the
table needs a mapping and its domain model, exactly as for the current value - history is
downstream of the same push.

```bash
# what has been recorded
docker compose -f docker/eventatlas/docker-compose.example.yml exec timescaledb \
    psql -U snaHistory -d sensinactHistory \
    -c 'select time, provider, service, resource, value_num from sensinact.history order by time desc limit 20;'

# and through the northbound: the Observations of one datastream
curl 'http://localhost:8080/event/rest/v1.1/Datastreams'
```

## Deployment model

Everything above is configured with environment variables against the four baked-in JSON files.
That is deliberate and stays supported. For a deployment you want to *describe* - diff it, review
it, keep it in a Model Atlas - there is a declarative alternative: mount a directory of
`EventAtlasDeployment` XMIs at `/opt/eventatlas/runtime/deployment` and the runtime applies them
as ConfigAdmin configurations.

```bash
docker run --rm -p 8080:8080 \
  -v $(pwd)/my-deployment:/opt/eventatlas/runtime/deployment \
  eventatlas:local
```

Two properties make this safe to try on a running deployment:

- **A section the model does not declare is not written.** Whatever the XMI leaves out keeps
  coming from the JSON files and their `$[env:…]` placeholders, so the model can take over one
  concern at a time.
- **A PID has exactly one writer.** Each configuration is stamped with
  `event.atlas.deployment.owner`, and a PID that already exists without that stamp - one of the
  baked-in JSON blocks - is left untouched, with a log line naming it. So a full deployment model
  applied to the stock image changes nothing until you start deleting JSON blocks. That holds only
  while both sides spell a PID identically: a factory instance name comes from the model (a
  broker's `id`, a channel's `name`), so the baked JSON has to use the same instance name it
  carries as its `id`/`name` property. The three MQTT instances were renamed for that on
  2026-09-15, and a test now compares the two sides on every build.

The immediately useful case is the history tuning the previous section pointed at, because
`sensinact.history.filter` and `sensinact.history.housekeeping` are owned by no JSON file here. A
`<history>` element with no `<storage>` child claims only those two:

```xml
<deployment:EventAtlasDeployment xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI"
    xmlns:deployment="https://fennec.eclipse.org/event.atlas/deployment/1.0"
    deploymentId="history-tuning">
  <history providerName="brokerHistory">
    <filters name="changes-only" changeMode="ON_CHANGE">
      <targets>brokerHistory</targets>
    </filters>
    <housekeeping name="ninety-days" retentionPeriod="P90D" maxDelete="50000"/>
  </history>
</deployment:EventAtlasDeployment>
```

Drop that in and the filter and the retention policy appear; the store stays exactly where it is.
Remove the file again and both are deleted.

Beware one thing when writing housekeeping by hand: `keepCount` and `maxDelete` of `0` mean
*unset*, not *unlimited* - the engine's sentinel is `-1`. The model omits any value that is not
greater than zero rather than writing a literal `0`, which would otherwise ask it to keep no values
at all.

### Credentials stay out of it

The model names the environment variable holding a password, never the password:
`passwordVariable="TIMESCALE_PWD"` becomes the ConfigAdmin value `$[env:TIMESCALE_PWD;default=]`,
resolved on delivery by the same interpolation plugin that fills the baked JSON. There is no
attribute a secret could go into — which matters because a deployment model is *content*: put it in
a Model Atlas and it is as readable as everything else there.

### Or keep it in the Model Atlas instead of a mount

The same image does both. The configurator consumes the `event-atlas-deployment` registry, so the
source is whichever provider feeds it — the mounted directory above
(`FileEObjectProvider~deployment`) or an Atlas registry (`AtlasEObjectProvider~deployment`, keyed by
`deploymentId`). Both are declared in `config.json`; the Atlas one is inert until the registry
exists, so it costs nothing when unused.

| Variable | Default | Purpose |
|---|---|---|
| `EVENTATLAS_DEPLOYMENT_REGISTRY` | `eventatlas-configurations` | Atlas registry holding the deployment object. An existing registry works if it is rooted at `Ecore#//EObject`; one pinned to a concrete type does not (`sensinactmapping` pins `ProviderMapping`) |
| `EVENTATLAS_DEPLOYMENT_OBJECT_ID` | `eventatlas` | which object to load. Leave it set when sharing a registry — otherwise every object is loaded and each one that cannot be keyed warns per pass |
| `EVENTATLAS_DEPLOYMENT_REFRESH_INTERVAL_MS` | `60000` | how often the object is re-read |

The metamodel has to be seeded into the Atlas as a schema (one file — it references nothing but
Ecore), in every stage the object passes through, because the Atlas deserializes the instance
server-side. Do not seed the same `deploymentId` into both the mount and the Atlas: two providers
would race for one entry.

Unlike the Data Atlas's atlas mode this one is **fail-soft** — an absent or unreadable object means
the baked JSON keeps serving, not an endpoint that answers 404 forever — so no start-up gate is
needed. The trade is silence, which is why the configurator logs what it applied, refused and
removed on every pass.

The full metamodel, the section-to-PID table, every refusal and the migration order are documented
in [`docs/event-atlas-deployment-model.md`](../../docs/event-atlas-deployment-model.md); two ready
examples ship in `org.eclipse.fennec.event.atlas.deployment/model/examples/`.

## DCAT publication

The image carries the publication bundles, and publishes nothing until three things line up. All
three are off by default, so a container started with no new variables behaves exactly as before.

1. **A model that declares it.** An `EventAtlasDeployment` with a `publications` registry, and at
   least one `interfaces` or `datasets` entry referencing it. See
   `model/examples/deployment-dcat-publication.xmi` and
   [the deployment guide](../../docs/event-atlas-deployment-model.md#publishing-to-a-dcat-catalogue).
   Nothing is published implicitly.
2. **A portal client**, mounted. It is the address of a DCAT.Atlas portal plus its credentials, so
   it is deployment configuration and is deliberately not baked into the image — the same split
   data.atlas makes.
3. **`EVENTATLAS_PUBLIC_BASE_URL`**, but only when an interface declares no `endpointUrl` of its
   own and the address has to be derived.

Mounting the client, with `docker/eventatlas/dcat/load/dcatclient.json` as the file to copy:

```yaml
  eventatlas:
    environment:
      JAVA_TOOL_OPTIONS: >-
        -Dconfigurator.initial=file:///opt/eventatlas/runtime/load/dcatclient.json
      EVENTATLAS_PUBLIC_BASE_URL: https://sensors.example.city
    volumes:
      - ./dcat/load:/opt/eventatlas/runtime/load:ro
```

```json
{
	":configurator:resource-version": 1,
	":configurator:symbolic-name": "org.eclipse.fennec.event.atlas.dcat.client",
	":configurator:version": "1.0.0",
	"org.eclipse.fennec.dcat.atlas.client~portal": {
		"dcat.portal": "portal",
		"base.uri": "http://dcatatlas:8080/rest/"
	}
}
```

`dcat.portal` is the name the model's `DcatPublication.portal` refers to. `base.uri` is the address
**this container** reaches the portal at — inside a compose network, the service name — not the
address the portal publishes its own identities under.

**A container without the mount has no client at all, and that is the off switch.** A declared
publication then waits and says so once per retry; it does not fail the deployment, and the rest of
the model is applied as usual.

**What it writes into the catalogue.** One `dcat:DataService` per published interface, one
`dcat:Dataset` per published dataset, and one `dcat:Distribution` per serving interface. The target
catalogue is expected to exist — creating catalogues is out of scope. A SHACL refusal is logged and
not retried until the model changes; a portal that is down is retried every
`EVENTATLAS_DCAT_RETRY_INTERVAL_MS`. Stopping the container withdraws nothing: the entries describe
a runtime that is coming back.

**Entries a previous run left behind.** What the runtime published lives in its memory, so a
restart cannot by itself tell that the model has dropped something: the entry would stay in the
catalogue for ever. The portal can answer it instead, because it stamps each entry with the system
that created it. Set `caller.system` in the mounted client file — that is the only place the
identity is configured, since the runtime asks the portal (`GET /whoami`) which caller it makes of
that client. Once per start, `EVENTATLAS_DCAT_RECLAIM_DELAY_MS` after activation, it asks what it
manages there and deletes what no current deployment declares. Give each publishing runtime its
own identity: with one value shared, each reclaim deletes the other's entries. Without a
`caller.system` the writes are anonymous, nothing is stamped and nothing is reclaimed — the log
says so, naming the header the portal reads.

## Building locally

```bash
./gradlew :org.eclipse.fennec.event.atlas.mapping.runtime:export.eventatlas.runtime_docker
mkdir -p docker/eventatlas/content
cp org.eclipse.fennec.event.atlas.mapping.runtime/generated/distributions/executable/eventatlas.runtime_docker.jar \
   docker/eventatlas/content/
cp -r org.eclipse.fennec.event.atlas.mapping.runtime/runtime docker/eventatlas/content/runtime
docker build -t eventatlas:local docker/eventatlas/
```

The exported jar also runs outside docker, which is the quickest way to check a config
change (the mount points below `/opt/eventatlas/runtime` are simply missing then):

```bash
java -Dgosh.args=--nointeractive -jar \
  org.eclipse.fennec.event.atlas.mapping.runtime/generated/distributions/executable/eventatlas.runtime_docker.jar
```

## Running

```bash
docker run --rm -p 8080:8080 -p 1883:1883 -p 8885:8885 \
  -v $(pwd)/my-mappings:/opt/eventatlas/runtime/mappings \
  -v $(pwd)/my-profiles:/opt/eventatlas/runtime/profiles \
  -v $(pwd)/my-deployment:/opt/eventatlas/runtime/deployment \
  eventatlas:local
```

Smoke tests:

```bash
curl http://localhost:8080/event/rest/sensinact/providers   # SensiNact provider list
curl http://localhost:8080/event/rest/v1.1                 # SensorThings serverSettings
curl http://localhost:8080/event/rest/v1.1/Things          # {"value":[…]}

# ingest: 200 pushed, 202 no mapping, 400 unreadable, 422 unknown model,
#         501 no codec for that format, 503 twin down
curl -i -X POST -H 'Content-Type: application/xml' --data-binary @payload.xmi \
     http://localhost:8080/event/rest/ingest/my-device
curl -i -X POST -H 'Content-Type: application/json' --data-binary @payload.json \
     http://localhost:8080/event/rest/ingest/my-device
```

Mappings must reference domain models resolvable in the runtime; add the domain model
bundles in a derived image (or extend the docker bndrun) for the sources you map. Until a
mapping produces a twin, `Things` and the provider list show only the built-in `sensiNact`
provider.

## Model inference

The image **always carries** the inference bundles; `configs/inference.json` decides whether they
do anything, and everything in it defaults to off. A container started with no new variables
ingests exactly as it did before the feature existed.

To switch it on:

```bash
docker run … \
  -e EVENTATLAS_INFERENCE_ENABLED=true \
  -e INFERENCE_NAMESPACE=https://your.org/inferred \
  -e METAMODEL_MCP_URL=https://your-public-host/mcp/inference \
  -e METAMODEL_MCP_TOKEN=… \
  -e ANTHROPIC_API_KEY=sk-ant-… \
  eclipsefennec/event.atlas
```

**There are two switches, and they gate different costs.**

| switch | gates | off means |
|---|---|---|
| `EVENTATLAS_INFERENCE_ENABLED` | **buffering** | the collector declines every unknown payload; no window opens, no memory held |
| `INFERENCE_NAMESPACE` | the **run**, i.e. the API spend | the service activates, logs that it has no namespace, and refuses every sample set |

`ENABLED=true` with an empty `INFERENCE_NAMESPACE` is a deliberate, useful state: payloads are
sampled and the sets dropped, so the log shows *what* would be inferred at no API cost.

Three things that surprise people:

- **The MCP server is reached by Anthropic, not by this container.** `METAMODEL_MCP_URL` must be
  publicly reachable over HTTPS; a `localhost` or docker-network address can never work, and it
  is never probed, so a wrong URL first shows up as a failed run.
- **An unset `ANTHROPIC_API_KEY` does not stop anything starting.** The chat service activates
  and the first run fails at the provider, landing as an `UNAVAILABLE` receipt. `INFERENCE_NAMESPACE`
  is the switch that governs spend, not the key.
- **`INFERENCE_MODEL` defaults to `claude-sonnet-4-6` on purpose.** Not because of a blocker —
  the one that used to force it is gone, since `fennec-ai` build 4 (2026-09-04) declares
  `ThinkingBlock`, so a `thinking` content block no longer fails to deserialize with
  `Cannot instantiate abstract EClass: ContentBlock`. It is simply the model this chain has
  actually been proven on end to end. Raise the default after a successful run, not before.
- **The provider's host is allow-listed in the image, as a literal** (`api.anthropic.com`). So
  repointing `ANTHROPIC_BATCH_URL` is not enough on its own — that host
  has to be added to `allowedHosts` too, which means rebuilding the config bundle. See
  [The batch path](#the-batch-path).

### The batch path

A run goes through the **batch** API, and since 2026-10-12 there is no other path: the synchronous
adapter was removed, because a synchronous request hits the provider's ~10-iteration tool budget and
returns `pause_turn` with no receipt — it could only ever half-finish the task. A batch runs about
twice as far. `BatchChatCompletionAdapter` is `configuration-policy=require`, so the
`event.atlas.model.inference.chat.batch` block is what publishes the completion at all; without it
every closed sample set is reported as having no completion, and nothing is spent.

**An unfinished turn is resumed rather than lost**, up to `INFERENCE_MAX_CONTINUATIONS` times.
Unfinished is wider than paused: a turn cut at the `max.tokens` cap is in the same state — the
assistant content is complete up to the cut and the next turn carries on from it — so both are
continued. Each continuation is a whole new batch with its own queueing, which is why
`INFERENCE_TIMEOUT` (900s here) is usually what stops a long run first, not the continuation count.

It needs two things a synchronous request did not, and **both fail after the batch has been
accepted**, so a missing one costs a billed run (issue #68):

- `org.eclipse.fennec.codec.jsonschema` must be deployed — it renders the request's output schema.
  Nothing imports it as a package, so `eventatlas.runtime_docker.bndrun` lists it by identity.
- the provider host must be in `org.eclipse.fennec.emf.osgi.urihandler.http`'s `allowedHosts` —
  submitting a batch is ungated, but every status poll and the result fetch are blocked without it.

`BatchInferenceWiringTest` pins both against the shipped configs and the resolved bndrun.

### Several southbound adapters share one run budget

Unknown payloads are kept apart per channel, and correctly so — the collector's window key is
`(source, namespaceUri, format)`, where `source` is the concrete MQTT topic or `rest/<channel>`.
Two adapters producing two different unknown models therefore build two independent sample sets
and infer two separate models, concurrently.

**The run budget, however, is global.** `INFERENCE_MAX_RUNS` counts runs across *all* channels in
a sliding `INFERENCE_TIMEOUT`-independent window (`intervalSeconds`, one hour), not per channel.
With the default of `1`:

- the first sample set to close takes the run;
- any other channel closing inside the same hour is **refused and its set discarded** — not
  queued behind it;
- a discarded set releases its fingerprint claim, so the channel can re-accumulate a window and
  try again later. It is recoverable, but the ordering is "whoever closes first wins".

If a runtime has several southbound adapters feeding unknown payloads, raise
`INFERENCE_MAX_RUNS` to at least the number of distinct unknown families you expect per hour.
The default is deliberately conservative — a floor to raise on purpose rather than a bill to
discover — and the component's own default is `5`.

Two related notes:

- `PARSE_ERROR` is one of the three outcomes offered to inference (with `MODEL_UNKNOWN` and
  `EMPTY`), and this image serves `POST /event/rest/ingest/{channel}`. So malformed input to an
  open ingest endpoint — truncated JSON, a wrong content-type, binary junk — is also an inference
  trigger. The run cap and the fingerprint dedup are what bound that, which is another reason to
  raise the cap deliberately rather than reflexively.
- There is **no topic or channel filter for inference**. It consumes whatever the ingest channels
  report as unknown. To scope it you narrow an ingest channel's `mqttTopics`, which narrows
  ingest too. The collector's `channels` property looks like a filter but only overrides the
  per-channel *close conditions*.

A draft is published to the Model Atlas for **human review**; nothing here registers an inferred
package into the running framework, and a promoted package is picked up on the next restart.
