# The event.atlas deployment model

An event.atlas runtime is configured through OSGi ConfigAdmin: a dozen PIDs spread over four
configurator JSON files, each value an `$[env:…]` placeholder, and roughly forty environment
variables to remember. That works, and for a single container it is hard to beat. It does not
scale to *describing* a deployment — you cannot diff two of them, validate one before it starts,
store one in a Model Atlas, or tell from the outside which knobs a given runtime actually uses.

The deployment model is the declarative alternative. One XMI instance of
`EventAtlasDeployment` describes the runtime — HTTP endpoint, Model Atlas binding, southbound
brokers and ingest channels, history storage with its filters and housekeeping policies, optional
model inference — and the `DeploymentConfigurator` turns it into exactly those ConfigAdmin
configurations.

- **Metamodel**: `org.eclipse.fennec.event.atlas.deployment/model/event-atlas-deployment.ecore`,
  nsURI `https://fennec.eclipse.org/event.atlas/deployment/1.0`, generated into `src-gen` as
  `org.eclipse.fennec.event.atlas.model.deployment`.
- **Examples**: `…deployment/model/examples/` — `deployment-docker.xmi` (a complete deployment)
  and `deployment-history-tuning.xmi` (the smallest useful step).

## It is additive, and that is the whole design

Nothing is forced. A runtime with no deployment model behaves exactly as before, and a runtime
*with* one keeps every setting the model does not mention.

Two rules make that safe:

**An absent section emits nothing.** The model has no notion of "unset means default" that would
overwrite a JSON value with a model default. If the XMI carries no `<http>` element, no HTTP PID is
written at all, and the whiteboard keeps coming from `configs/sensinact.json`. So a deployment can
be migrated one concern at a time.

**A PID has exactly one writer.** Every configuration the configurator writes is stamped with
`event.atlas.deployment.owner = <deploymentId>`. Before writing, it looks:

| what it finds | what it does |
|---|---|
| no configuration | creates it, stamped |
| a configuration it stamped for this deployment | updates it |
| a configuration stamped for a *different* deployment | leaves it alone, warns |
| a configuration with no stamp | leaves it alone, warns |

The last row is the important one. A block still present in a configurator JSON bundle *wins*, and
you get a log line naming the PID:

```
Deployment 'eventatlas-docker': sensinact.history.timescale already exists and was not written
from a deployment model - left untouched. Remove it from the configurator JSON to let the model
own it.
```

That is not a failure — it is the model telling you which JSON block to delete next. It also means
applying `deployment-docker.xmi` to the shipped image changes nothing until you start removing
blocks, which makes the migration reversible at every step.

**That claim only holds while both sides spell a PID identically, and it is enforced rather than
asserted.** A factory instance name is derived from the model — a broker's `id`, a channel's
`name`, a filter's `name` — so a shipped JSON block called `~broker` whose `id` property is
`eventatlas-broker` is a *different* PID from the one the model writes. The guard never sees it,
both configurations end up active, and for the MQTT channels that means every payload ingested once
per client. The shipped configuration was wrong in exactly that way until 2026-09-15.
`ShippedConfigOverlapTest` now reads the configurator JSONs the image actually ships and fails if
the example would create any PID instead of claiming it, so the two cannot drift apart again.

A model that shrinks cleans up after itself: PIDs a previous version of the same deployment wrote
and this one no longer asks for are deleted. Removing the model from the registry deletes
everything it wrote. Deactivating the *bundle* deletes nothing — ConfigAdmin is persistent by
design, and a bundle refresh must not tear down a running runtime.

**That survives a restart**, which takes a deliberate read-back: ConfigAdmin is persistent while
the configurator's own bookkeeping is not, so after a restart it would otherwise compute an empty
stale set and leave every previously written PID behind — owned, orphaned and still active. Edit a
model while the runtime is down (rename a filter, drop a channel) and you would get both the old
and the new. The first pass for a deployment therefore adopts what it wrote last time by listing
configurations carrying its own `event.atlas.deployment.owner` stamp.

## How the model reaches the runtime

Exactly the way mappings and profiles do: as content of a named EObject registry,
`event-atlas-deployment`, keyed by `deploymentId`. Both config bundles already declare the registry
and a `FileEObjectProvider` for it, so there is nothing to wire:

- **docker image** — the provider reads `/opt/eventatlas/runtime/deployment`. Mount a directory
  there, drop XMIs in, done.
- **local playground** — `…local.config/configs/config.json` declares the provider with no
  `locations`; add one pointing at a directory of deployment XMIs.
- **Model Atlas** — because it is registry content, an `AtlasEObjectProvider` can feed it instead,
  which puts deployments under the same versioning and drift handling as mappings.

Each file provider is **gated on the metamodel it reads**: `required.nsuris` holds the load back
until that EPackage is registered, and the provider then loads once. A provider you declare
yourself needs the same entry —
`"required.nsuris": ["https://fennec.eclipse.org/event.atlas/deployment/1.0"]` — because a file
provider walks its locations only at activation. Without the gate it can read the directory before
the metamodel bundle has started, skip every file with a `PackageNotFoundException` and publish an
empty registry, and nothing will retry until the next restart.

The registry replays its content when the configurator binds, so the model may arrive before or
after the component starts. Registry callbacks run under the registry's lock, so the configurator
hands the work to a single-threaded executor: ConfigAdmin updates reactivate components and must
not run under that lock.

## Migrating: start with history tuning

`deployment-history-tuning.xmi` is the recommended first step because it collides with nothing. The
history rework introduced two factory PIDs — `sensinact.history.filter` and
`sensinact.history.housekeeping` — that **no configurator JSON file in this repository writes**.
Declaring a `<history>` section *without* a `<storage>` child claims only those:

```xml
<history providerName="brokerHistory">
  <filters name="temperature-deadband" changeMode="DEADBAND" changeThreshold="0.5"
      changeMaxInterval="PT30M">
    <targets>brokerHistory</targets>
    <includeResources>{"resource": {"value": "temperature", "type": "EXACT"}}</includeResources>
  </filters>
  <housekeeping name="ninety-days" retentionPeriod="P90D" maxDelete="50000"/>
</history>
```

`storage` is optional for exactly this reason. Drop that file into the deployment directory of a
running runtime and the filters and policies appear; the store itself stays where it is.

From there, take over one section at a time: add `<storage>` to the model *and* delete
`configs/timescale.json` in the same change, add `<http>` and delete the whiteboard blocks from
`configs/sensinact.json`, and so on.

## Credentials are never in the model

The model names the **environment variable** that holds a password, never the password:

```xml
<storage xsi:type="deployment:TimescaleStorage" host="timescale" user="snaHistory"
    passwordVariable="TIMESCALE_PWD"/>
```

`MqttBroker.passwordVariable` and `TimescaleStorage.passwordVariable` are emitted as the
ConfigAdmin value `$[env:<name>;default=]`; blank omits the property entirely. There is no
attribute that could hold a secret, which makes leaking one structurally impossible rather than a
matter of discipline.

**This is not over-caution — it follows from where the model lives.** A deployment model is
*content*: stored in a Model Atlas it is exactly as readable as every other object there, and a
Model Atlas is commonly fronted so that reads are public while only writes are authenticated (on
`modelatlas.cloud`, route 8 serves every GET unauthenticated and only writes take basic-auth). A
password attribute would therefore be a password published on the open web. The Data Atlas reached
the same conclusion for its own configuration model and keeps its JDBC credential in a Configurator
resource instead.

The indirection resolves because the Felix interpolation plugin is an OSGi
`ConfigurationPlugin`, and Configuration Admin invokes those when properties are **delivered to the
target service** — not when the configuration is created. A value written through the ConfigAdmin
API is interpolated exactly like one from a configurator JSON resource, so a model-owned PID still
gets its credential from the environment.

## Model Atlas mode

Because the configurator consumes a *registry* rather than fetching for itself, the same bundle and
the same image serve both config sources — the choice is which provider feeds
`event-atlas-deployment`:

| source | provider | where the model lives |
|---|---|---|
| file | `FileEObjectProvider~deployment` | a mounted directory of XMIs |
| Model Atlas | `AtlasEObjectProvider~deployment` | an object in an Atlas registry, keyed by `deploymentId` |

Both are declared in the docker image's `config.json`, so atlas mode needs no second image variant
and no second bundle. (The Data Atlas needs `runtime.config` vs `runtime.config.atlas` and two image
tags for exactly this, because its bootstrap component differs per source.)

Three things to know before seeding one:

- **Whether it needs a registry of its own depends on that registry's `root.eclass.uri`.** A
  registry pinned to a concrete type cannot hold a deployment — `sensinactmapping` pins
  `ProviderMapping` — but one rooted at `Ecore#//EObject` holds anything, so a general-purpose
  configuration registry can be shared with another product. Sharing needs `object.ids`: without
  it the provider loads *every* object the registry lists and warns once per pass per object whose
  key feature it cannot derive (`No key derivable … - skipping it`), which on a shared registry is
  a warning a minute. Naming the object loads exactly that one — and the sync skips foreign
  objects rather than failing, so the cost of getting this wrong is noise, not breakage.
- **The metamodel must be seeded as a schema, in every stage the object passes through.** The Atlas
  deserializes the stored instance server-side, so it needs `event-atlas-deployment.ecore`
  registered — in `draft` *and* `release` if updates go through a staged transition, because each
  stage resolves against its own schema view. The seed set is two files: besides Ecore the
  metamodel references the shared atlas configuration model
  (`https://eclipse.org/fennec/atlas/configuration/1.0.0`, from `eclipse-fennec/fennec.models`),
  which is where `DcatPublication` lives. Without that schema the Atlas cannot read a deployment
  that declares a publication. **Re-seed it after any `.ecore` change**, in every stage — the Atlas
  deserializes against the schema it holds, not the one in your checkout, and the nsURI does not
  move on a datatype change. An Atlas still holding the pre-#61 schema rejects durations exactly
  as before.
- **Do not seed the same `deploymentId` into both sources.** The file provider seeds the registry
  and the Atlas provider syncs on top; the same id from both means two writers racing for one
  entry, exactly like a mapping mounted *and* served from the Atlas.

Unlike the Data Atlas's atlas mode, this one is **fail-soft**: an unreadable or absent configuration
means the configurator writes nothing and the baked JSON keeps serving. There is no need for a
start-up gate that probes the object — a missing model degrades to "the image defaults apply", not
to "every endpoint answers 404 forever". The cost of that is silence, so the configurator logs what
it applied, refused and removed on every pass.

## What each section writes

| model section | ConfigAdmin PIDs |
|---|---|
| `http` | `org.apache.felix.http~eventHttp`, `JakartarsServletWhiteboardRuntimeComponent~<whiteboardName>`, `sensinact.northbound.rest` |
| `atlas` | `org.eclipse.fennec.model.atlas.rest.client~atlas`, `AtlasEObjectProvider~atlas` |
| `brokers` | `sensinact.southbound.mqtt~<id>`, one per broker |
| `channels` (MQTT) | `event.atlas.southbound.mqtt~<name>`, one per channel |
| `channels` (REST) | `event.atlas.southbound.rest`, once — one application serves every REST channel |
| `channels` (any `codecTypeMapId`) | `event.atlas.southbound.ingest` |
| `history.storage` | `sensinact.history.timescale` or `sensinact.history.inmemory`, plus `sensinact.sensorthings.northbound.rest` |
| `history.filters` | `sensinact.history.filter~<name>` |
| `history.housekeeping` | `sensinact.history.housekeeping~<name>` |
| `inference` | `event.atlas.southbound.sampling`, `event.atlas.model.inference` |
| `publications`, `interfaces`, `datasets` | **nothing** — they are read by the publication handler, not written to ConfigAdmin |

Three of those are worth spelling out.

**`history.providerName` is written twice on purpose.** It is the name the store registers under
*and* the name the SensorThings northbound asks for (`history.provider`). Those two have always had
to agree, and getting them out of step yields Observations with a single row and no error. In the
model it is one attribute, so they cannot disagree.

**The mapping metamodel's nsURI is added to `required.nsuris` automatically.** That gate postpones
the Atlas sync until the listed EPackages are registered, and omitting
`https://fennec.eclipse.org/event.atlas/mapping/1.0` postpones it forever — silently. List only your
domain models; the metamodel is added for you.

**A REST channel writes no per-channel configuration.** The channel is a path segment of
`POST <whiteboard base>/ingest/{channel}` and one Jakarta-RS application serves them all. What the
model does write is that application's whiteboard target — without an application of its own it
would join the whiteboard's default application, which the SensorThings application shadows, and
never be invoked. Declaring a REST channel therefore needs an `<http>` section; without one it is
refused with a logged problem.

## Publishing to a DCAT catalogue

A runtime can put its own northbound interfaces into an open-data catalogue. The model declares
what to publish; the omittable `org.eclipse.fennec.event.atlas.publication.dcat` bundle does the
publishing, through a DCAT.Atlas portal client.

**Nothing is published implicitly.** An interface or a dataset is published only when it references
a `DcatPublication` in the `publications` registry. A model with none of the three sections behaves
exactly as before, and a runtime without the bundle ingests exactly as before.

**`DcatPublication` is the class of the shared atlas configuration model**
(`org.eclipse.fennec.atlas.configuration.model`, nsURI
`https://eclipse.org/fennec/atlas/configuration/1.0.0`), the same one the Data Atlas references, so
a publication is declared the same way in both. A deployment XMI does not change for it: the
`publications` elements are typed by the reference that contains them and name no namespace of
their own.

**These sections write no ConfigAdmin at all.** They are read by a second listener on the same
`event-atlas-deployment` registry, which claims no PID — so the one-writer-per-PID rule is
untouched, and a publication section can be added to a model that already configures a runtime
without any risk of a collision.

### What the sections become

| model | DCAT |
|---|---|
| an `interfaces` entry with a `publication` | one `dcat:DataService` |
| a `datasets` entry with a `publication` | one `dcat:Dataset`, and one `dcat:Distribution` per serving interface |
| a `publications` entry | the target catalogue and the metadata of both: publisher, licence, keywords, themes, contact |

An interface needs no dataset. A data service with a title, a publisher and an endpoint URL is
already a complete catalogue entry, so publishing the API alone is a valid first step.

**The sections describe interfaces, they do not configure them.** SensorThings REST, the
SensorThings MQTT broker and the northbound REST API are switched on by `configs/sensinact.json`.
An interface declared here that the runtime does not serve is advertised and answers nothing.

### The two configurations that are not in the model

| what | where | why not in the model |
|---|---|---|
| the public base URL of this runtime | `event.atlas.publication.dcat`, in the config bundles (`configs/dcat.json`) | a runtime behind a proxy cannot know the address its readers use |
| the portal: address, name, credentials | the factory PID `org.eclipse.fennec.dcat.atlas.client`, **mounted** | a deployment model is content; a portal credential is not |

The portal client is mounted rather than baked in, the same way data.atlas does it. The image
reads it with the Felix configurator's initial pass:

```yaml
volumes:
  - ./dcat/load:/opt/eventatlas/runtime/load:ro
environment:
  JAVA_TOOL_OPTIONS: >-
    -Dconfigurator.initial=file:///opt/eventatlas/runtime/load/dcatclient.json
```

`docker/eventatlas/dcat/load/dcatclient.json` is the file to copy. **A container started without it
has no client, and that is the off switch**: a declared publication then waits, and says so once per
retry, instead of publishing to a portal nobody named. The client names its credentials by
environment variable (`auth.token.env`, `auth.apikey.env`), the same rule the rest of this model
follows.

`DcatPublication.portal` names a configured client, not an address. A publication that names no
portal uses the single configured client; with two clients and no name it is refused, because
choosing which catalogue receives open data is not a decision a runtime may take.

### Endpoint URLs: declared or derived

An interface that declares an `endpointUrl` is published with it. An interface that declares none
gets one built from the configured public base URL, the mount path of the `http` section, and the
path of its kind — `v1.1` for `SENSORTHINGS_REST`, `sensinact` for `NORTHBOUND_REST`.

**Deriving therefore needs an `http` section, and an `http` section claims a PID.** In a runtime
whose `configs/sensinact.json` already owns `org.apache.felix.http~eventHttp`, that section is
refused with a warning and the derived URL never arrives. Either declare the URLs, as
`model/examples/deployment-dcat-publication.xmi` does, or migrate the `http` section as a whole.
Do not half-do it.

### What happens afterwards

| event | result |
|---|---|
| the model is updated | the whole deployment is re-planned; entries the new plan no longer has are deleted from the portal |
| the model leaves the registry | the deployment is withdrawn — datasets first, then data services |
| the portal refuses (SHACL, model constraint) | logged, and not retried until the model changes: the declaration is wrong |
| the portal is down, or has no client yet | retried every `retry.interval.ms` |
| the runtime stops | **nothing is withdrawn** — the entries describe a runtime that is coming back |
| the runtime restarts with a shrunken model | the reclaim pass deletes what the previous run published and the new model no longer declares — **if the client writes under an identity**, see below |

### Reclaiming a previous run's entries

What the handler published is kept in memory, so a restart starts out believing it published
nothing: on its own it would reconcile only against the current model, and an entry dropped while
the runtime was down would stay in the catalogue for ever. The portal can answer that question
instead, because it stamps every entry with the identity of the system that created it
(`managedBy`), and from then on only that system may change or delete it.

**One setting switches it on, in one place:** `caller.system` on the mounted
`org.eclipse.fennec.dcat.atlas.client` configuration — the identity this runtime writes as. The
handler does not configure it a second time. It asks the portal (`GET /whoami`) which caller the
portal makes of the client, and that answer, not a setting of ours, is what the writes were
stamped with: a gateway in front of the portal may overwrite the header the identity travels in,
and the value it writes is the one that counts.

Two cases leave nothing to reclaim, and the handler names both in the log rather than retrying:

| what the portal answers | what it means | remedy |
|---|---|---|
| no identity | `caller.system` is unset, or it travels in a header this portal does not read — so the writes were never stamped | set `caller.system`; `GET /whoami` also reports the header name the portal reads |
| no `/whoami` | the portal predates the endpoint and cannot say what this runtime published | update the portal |

The pass runs **once per start**, `reclaim.delay.ms` after activation (30 s by default): it asks
each portal which of its entries carry this runtime's identity and deletes the ones no current
deployment declares. The delay is a settle time, because the registry delivers deployments one at a time and
has no "initial load done" signal — a deployment that arrives later looks like an entry no model
declares and is deleted, then published again by its own sync a moment later. Raise it where
deployments come from a Model Atlas rather than a mounted file. A pass that cannot reach every
portal does nothing at all and retries, since a partial view of what this system manages would
delete the part it could not see.

**One identity per publishing runtime.** Two runtimes sharing a `caller.system` each see the
other's entries as their own, and each reclaim deletes the other's. Entries written without an identity are
anonymous: they claim nothing, and no reclaim ever touches them. Where a gateway fronts the portal
it writes the caller header itself and strips the client's, so there the gateway's value is the one
that counts.

A sync is all-or-nothing per deployment. Half a deployment would leave dangling `servesDataset`
links and make the bookkeeping lie.

### When nothing is published

Work down this list; each step is silent on its own.

1. Is the bundle deployed? Without it, `DeploymentConfigurator` warns once that the model declares
   a publication that nothing can carry out.
2. Is `event.atlas.publication.dcat` configured? The component requires a configuration, so without
   one it stays unsatisfied and registers no handler — `scr:list` is where that shows.
3. Is a `dcat.atlas` client configured? The handler says so, once per retry.
4. Does the model name the right `portal` and an existing `catalog`? Creating catalogues is out of
   scope; the catalogue is expected to exist.
5. Did the model reach the registry at all? The provider logs
   `Registry event-atlas-deployment: initial load complete (N entries)`. `0 entries` with files in
   the directory means they were skipped — check for `PackageNotFoundException` and for the
   provider's `required.nsuris`.

## Refusals

The configurator collects problems rather than throwing: a section that is wrong does not stop the
others. Each refusal is logged, and the configuration behind it is not written.

| refused | why |
|---|---|
| `atlas` without `baseUri` or `scope` | neither has a sensible default; a wrong scope yields no EPackages and no error |
| an MQTT channel with no `topics` | the adapter refuses to activate rather than consume a whole shared broker, so writing it would only produce a failed component |
| a JSON channel with no `codecTypeMapId` anywhere | JSON payloads do not name their model; untyped, every one of them is dropped by the deserializer |
| a REST channel with no `http` section | there is no whiteboard to mount the ingest application on |
| `changeMode="DEADBAND"` with no threshold | a deadband of zero is not a deadband |
| a housekeeping policy with neither `retentionPeriod` nor `keepCount` | it would delete nothing, or everything |
| a publication with no `publisherName` or no `licenseUri` | the portal's shapes refuse a data service without a publisher and a distribution without a licence |
| an interface with no `endpointUrl` and no public base URL | a derived address would be a guess, and a wrong address in a catalogue is worse than an absent entry |
| a `SENSORTHINGS_MQTT` interface with no `endpointUrl` | its protocol, its port and usually its host are not the HTTP ones, so nothing can be derived |
| a dataset no published interface serves | it would have no distribution |

## Two details that bite

**`keepCount` and `maxDelete` of `0` mean "unset", and are omitted rather than written.** The
history engine uses `-1` as its unset sentinel for both. A literal `0` would therefore not mean
"no limit" but "keep no values" and "delete no rows" — the first of which deletes the whole table
on the next run. The planner omits any value that is not greater than zero, and a test pins that.

**Durations are ISO-8601 literals, and the `EDuration` datatype is a `String` on purpose.**
`changeMaxInterval`, `retentionPeriod` and `schedulePeriod` are written as `PT30M`, `P90D`,
`PT24H`, and the planner parses them with `Duration.parse` — an unparseable one is a refusal that
skips that filter or policy, not a load failure.

Typing them as `java.time.Duration` is what you would reach for first, and it makes the model
unusable in a Model Atlas (issue #61). A Duration has no `valueOf(String)` and no `String`
constructor, so its only conversion can live in a GenModel `create`/`convert` body — which is
applied at *code generation* time and reaches the generated factory only. A Model Atlas loads a
registered `.ecore` **dynamically**, with no generated code on its classpath, so the reflective
`EFactoryImpl.createFromString` runs instead and rejects every instance carrying a duration with
`The value 'PT10M' is invalid`. The failure is silent in the direction that matters: the
configurator is fail-soft, so a runtime whose deployment object never arrived starts cleanly and
simply keeps its baked-in configuration. `DynamicDeploymentPackageTest` loads the examples against
a package built from the `.ecore` alone and is the guard.

**So: no `java.time` type, and no other type without a string form, belongs in this metamodel.**
Carry the literal as a `String` and parse it where it is consumed. The mapping metamodel's
`EInstant` is the same datatype for the same reason.

## Changing the metamodel

`src-gen` is generated by bnd `-generate` from the `.genmodel` at build time — never hand-edit it.
One trap: **the generate task's up-to-date check does not notice an edit to the `.ecore` alone.**
An ecore-only change appears to regenerate and silently does not. Force it:

```bash
./gradlew :org.eclipse.fennec.event.atlas.deployment:generate --rerun-tasks
```

The `.genmodel` is mechanically derived from the `.ecore` (every classifier and feature listed), so
after adding a classifier, add the matching `genClasses` / `genFeatures` entry too.

## Testing

`DeploymentPlannerTest` covers the translation — every section, every refusal, and the two traps
above — against `DeploymentPlanner`, which is pure and needs no framework.
`ExampleDeploymentTest` loads the shipped example XMIs the way a runtime would and plans them,
so an example that stops parsing fails the build rather than misleading a reader.
`DynamicDeploymentPackageTest` loads the same examples against a package built from the `.ecore`
alone, with the generated one deliberately shadowed — the way a Model Atlas loads a registered
schema. That is the pass a generated factory hides, so run it in your head before adding a
datatype.
