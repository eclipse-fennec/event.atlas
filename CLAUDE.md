# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repository is

`event.atlas` — "Fennec Event Atlas", part of the
[Eclipse Fennec](https://projects.eclipse.org/projects/technology.fennec) project (EPL-2.0).
A **bnd/OSGi + Gradle hybrid workspace** (the shared `fennec-gradle` scaffolding) whose subject
is the **Eclipse SensiNact mapping**: turn instances of a domain-specific EMF model into
SensiNact digital-twin providers declaratively, via a mapping XMI instead of hand-written
transformation code — plus the runtime that hosts it (launch + docker assemblies) and the
southbound adapters that feed payloads in.

Bnd projects (a directory with a `bnd.bnd`; the bnd workspace plugin sweeps each into the
Gradle graph automatically):

| Directory | Contents |
|---|---|
| `…event.atlas.mapping` | the mapping metamodel (`model/event-atlas-mapping.ecore` → `src-gen`) + the mapping engine + its DS components |
| `…event.atlas.mapping.ocl` | `OclExpressionEvaluator` — the only bundle here that depends on an expression language: it binds the mapping engine's `ExpressionEvaluator` port to the Fennec m2x OCL engine, so a `FeatureMapping.expression` is read where it is deployed and produces nothing where it is not. Same shape as `…model.inference.chat`. Added 2026-11-04 (#91) |
| `…event.atlas.deployment` | the **deployment** metamodel (`model/event-atlas-deployment.ecore` → `src-gen`) + `DeploymentConfigurator`, which turns an `EventAtlasDeployment` XMI into ConfigAdmin configurations. Additive: an absent section is not written, and a PID another writer already owns is left alone. See `docs/event-atlas-deployment-model.md` |
| `…event.atlas.mapping.tests` | OSGi integration tests (Felix via the bnd launcher) + the domain test models |
| `…event.atlas.mapping.runtime` | **no code** — carries `launch.bndrun` and `eventatlas.runtime_docker.bndrun`, and the `runtime/{mappings,profiles,deployment}` mount-point skeleton |
| `…event.atlas.mapping.local.config` | resource-only configurator bundle for `launch.bndrun` (Model Atlas client + file providers, including the `event-atlas-deployment` registry + the MQTT/REST southbound wiring + the timescale history store + `dcat.json`, the DCAT publication handler) |
| `…event.atlas.mapping.docker.config` | resource-only configurator bundle baked into the docker image — five resources: `config.json` (file providers — mappings, profiles and the `event-atlas-deployment` registry — + Model Atlas client + MQTT southbound), `sensinact.json` (session manager, the named HTTP/Jersey whiteboards, northbound REST, SensorThings REST + MQTT broker), `timescale.json` (the history store), `inference.json` (model inference, **off unless `EVENTATLAS_INFERENCE_ENABLED` and `INFERENCE_NAMESPACE` are set**; it also carries the outbound host allow-list the batch path needs) and `dcat.json` (the DCAT publication handler — `public.base.url` and the retry interval; the portal client itself is **mounted**, not baked in) |
| `…event.atlas.mapping.test.component` | test-only southbound simulator (`WeatherReportsSimulator`), renders a WeatherReports XMI periodically and pushes it |
| `…event.atlas.southbound.common` | the shared southbound ingress: `PayloadIngest` deserializes a payload (XMI or JSON), pushes it and reports an `IngestResult` (`APPLIED`, `NO_MAPPING`, `MODEL_UNKNOWN`, `PARSE_ERROR`, `FORMAT_UNSUPPORTED`, …), plus the optional `UnknownModelHandler` hook it offers unhandled payloads to |
| `…event.atlas.southbound.sampling` | `PayloadSampleCollector` — the `UnknownModelHandler` implementation that buffers unhandled payloads per channel and hands a closed `PayloadSampleSet` to a `PayloadSampleSetHandler` |
| `…event.atlas.model.inference` | `ModelInferenceService` — the `PayloadSampleSetHandler` that turns a closed sample set into a model draft: fingerprint dedup, run rate limit, one prompt, one agentic completion, then a receipt. Carries **no EMF dependency**, which is what makes "never registers an inferred package locally" structural, and talks to an AI stack only through its own `ChatCompletion` port |
| `…event.atlas.model.inference.chat` | `BatchChatCompletionAdapter` — the only bundle here that depends on an AI stack: binds the `ChatCompletion` port to a Fennec AI `BatchChatCompletionService`, runs the completion as a batch and resumes an unfinished turn until the agent reaches its structured answer. Not deploying it is one way a runtime opts out of inference; since 2026-09-04 configuration is the other. The synchronous `ChatCompletionAdapter` was deleted on 2026-10-12 (#75): a synchronous request stops at the provider's ~10-iteration budget, so it could only ever half-finish the task |
| `…event.atlas.mqtt.southbound.adapter` | `MqttPayloadListener` — binds a SensiNact MQTT handler's topics and feeds each payload through `PayloadIngest` |
| `…event.atlas.rest.southbound.adapter` | `PayloadIngestResource` — `POST <whiteboard base>/ingest/{channel}`; the HTTP status mirrors the `IngestResult` outcome |
| `…event.atlas.publication.dcat` | `DcatPublicationConfigurator` — the omittable publication handler: a second listener on the `event-atlas-deployment` registry that turns the model's publication sections into `dcat:DataService` / `dcat:Dataset` entries in a DCAT.Atlas portal. Writes **no** ConfigAdmin and claims no PID, so the one-writer-per-PID rule is untouched. `configuration-policy=require`: a runtime without an `event.atlas.publication.dcat` configuration registers no handler, which is what `DeploymentConfigurator` counts to warn that a declared publication has no carrier |

`docker/eventatlas/` (not a bnd project, in `bnd_exclude`) holds the Dockerfile and
`docker-compose.example.yml` (the image plus a TimescaleDB, the runnable history example); its
`content/` staging dir is git-ignored (see `docker/eventatlas/README.md`).

Java packages follow the BSNs: `org.eclipse.fennec.event.atlas.mapping` (hand-written) and
`org.eclipse.fennec.event.atlas.model.mapping` (generated, genmodel `basePackage`
`org.eclipse.fennec.event.atlas.model`).

**The nsURI is load-bearing.** Every mapping XMI names
`https://fennec.eclipse.org/event.atlas/mapping/1.0` in its root element, so changing it
invalidates all of them at once (`PackageNotFoundException` on load). If it ever changes,
`grep -rl` the old URI over `**/*.xmi` and the docs and re-run the build — the OSGi tests load
XMIs from `data/` and fail loudly.

## Build & test

Requires **Java 21** (`javac.source/target: 21` in `cnf/ext/fennec.bnd`). bnd toolchain is the
**7.4.0 snapshot** (`gradle.properties`, from the bndtools snapshot repo) — released 7.3.0 has a
`-pom` snapshot regression that breaks bundle jars. Always use the Gradle wrapper.

```bash
./gradlew clean build            # codegen, compile, JUnit, OSGi tests, coverage
./gradlew :org.eclipse.fennec.event.atlas.mapping:test --tests '*ProviderModelMapperTest*'
./gradlew :org.eclipse.fennec.event.atlas.mapping.tests:testOSGi   # OSGi tests alone
./gradlew codeCoverageReport     # aggregate JaCoCo (xml for Sonar + html)
./gradlew perfTest               # @Tag("perf") only — excluded from `build`
./gradlew remoteTest             # @Tag("remote") only — excluded from `build`
./gradlew :org.eclipse.fennec.event.atlas.mapping.runtime:export.eventatlas.runtime_docker  # docker runtime jar
./gradlew sbom                   # CycloneDX SBOM of the docker runtime → …mapping.runtime/generated/sbom/
./gradlew bndUpdates             # report: newer versions in the .mvn indexes (micro policy)
```

**SBOM and vulnerability scan (#105).** `./gradlew sbom` fetches the `org.gecko.bnd.sbom`
exporter (a snapshot from Sonatype's Central Snapshots) into `cnf/cache/sbom-exporter/` and
exports `eventatlas.runtime_docker.bndrun` with it — the resolved `-runbundles` plus framework,
i.e. what goes into the image, not the build tools. The bndrun includes `cnf/sbom/plugin.bnd`
only once that jar exists, so resolve, build and export never need it. `.github/workflows/sbom.yml`
scans the SBOM with Trivy and **fails on fixable HIGH/CRITICAL findings**; `bndVulnerabilities`
(`-PbndUpdateTrivy=<trivy.json> -PbndUpdateSbom=<sbom.cdx.json>`) names the smallest fixing
version within the policy. A fix is a version bump in `cnf/ext/central.mvn` plus a re-resolve of
the three runtime bndruns. The SBOM target list is `sbomBndruns` in the root `build.gradle`.

Baseline as of 2026-12-04: `./gradlew clean build` is green — **119 OSGi tests, 1 `@Disabled`**
(`ModelManagerAdminResourceProbeTest`, a destructive probe that adds a dynamic attribute to the
shared generated `Admin` EClass) — plus **545 plain-JUnit tests** across thirteen projects. The
mapping project contributes 252 of them (`ProviderModelMapperTest`, `ChangeRuleFilterImplTest`,
`BindingResolverTest`, `MappingProfileValidationTest`, `GeneratedResourceValidationTest`,
`DynamicMappingPackageTest`, `AdminResourceGateTest`, `CollectionFilterTest`,
`FilteredServiceSourceTest`, the #91 set — `ValueConverterMappingTest`,
`ValueFunctionMappingTest`, `ConstantResourceValueTest`, `ScaledResourceValueTest`,
`ExpressionMappingTest` — and the payload-named-service set, `ServiceNameMappingTest` and
`ForEachServiceTest`, `AdminFeatureMappingTest`, `ResourceMetadataMappingTest`); the deployment project 52 (`DeploymentPlannerTest`,
`DeploymentConfiguratorImplTest`, `ExampleDeploymentTest`, `ShippedConfigOverlapTest`,
`DynamicDeploymentPackageTest`); `…mapping.ocl` 16; `…publication.dcat` 30
(`DcatMapperTest`, `ExamplePublicationTest`).

- **`build` already runs `testOSGi`** — the tests project's `check` depends on it, so a plain
  `./gradlew build` launches Felix. No need to add `testOSGi` to the command line.
- **bnd `resolve`/`export` tasks are not parallel-safe in this workspace** — CI passes
  `gradle-parallel: false` for exactly this reason. Don't add `--parallel` locally when
  resolving or exporting. Nor can one invocation both resolve and export the *same* bndrun:
  `resolve.eventatlas.runtime_docker` writes the file `export.eventatlas.runtime_docker` reads
  with no declared dependency, so Gradle's task validation fails the export. Run them as two
  invocations (CI resolves only `launch`, so it is unaffected).
- Plain-JUnit tests live in each bnd project's **`test/`** folder (JUnit 5 + Mockito + AssertJ,
  pinned in the root `build.gradle`, applied to every subproject). OSGi tests live in
  `…mapping.tests/src/` and run in a real framework via `@ExtendWith(ServiceExtension.class)` +
  `@InjectService`.
- The tests project needs its per-project `build.gradle` pointing `testOSGi` at the **resolved**
  bndrun — without it the raw bndrun is launched and the runpath fails to assemble
  (`NoClassDefFoundError: org/osgi/framework/ServiceListener`):
  ```gradle
  def resolveTask = tasks.named("resolve.test") { outputBndrun = layout.buildDirectory.file("test.bndrun") }
  tasks.named("testOSGi") { bndrun = resolveTask.flatMap { it.outputBndrun } }
  ```
- **`coverageFloorBundles` in `build.gradle` is empty**, so the 30 % JaCoCo tripwire is inert.
  The mapping engine is covered by the *OSGi* tests, whose exec file
  `jacocoTestCoverageVerification` does not read. Add the bundle once its `test/` folder clears
  the floor on its own.
- License headers (EPL-2.0) are enforced by `.licenserc.yaml` (apache/skywalking-eyes) inside the
  shared CI workflow; many file types are exempt (`paths-ignore`, incl. `**/src-gen/**`, `cnf/**`,
  `*.xmi`, `*.ecore`).

## Running the runtime

Two bndruns live in `…mapping.runtime` (`…mapping/launch.bndrun` is an older leftover):

```bash
./gradlew :org.eclipse.fennec.event.atlas.mapping.runtime:run.launch      # dev runtime, Felix
./gradlew :org.eclipse.fennec.event.atlas.mapping.runtime:resolve.launch  # recompute -runbundles
./gradlew :org.eclipse.fennec.event.atlas.mapping.runtime:export.eventatlas.runtime_docker
```

- `launch.bndrun` — dev playground: mapping engine + SensiNact gateway + Gogo shell + the
  Model Atlas client + the history store. It does **not** carry `…mapping.test.component` or any
  domain model any more — add both to `-runrequires` (and re-resolve) if you want the simulator to
  push, otherwise the mapping's `providerClasses` stay unresolved. `local.config` points the client
  at `http://localhost:8080/atlas/rest`, scope `jena` — where the model.atlas jena container
  publishes, per `docker-compose-jena.yml` in `eclipse-fennec/model.atlas`. Because the Atlas owns
  8080, `configs/sensinact.json` puts the runtime's own whiteboard on **8090**, so the local REST
  bases are `http://localhost:8090/event/rest/{sensinact,v1.1,ingest}` — otherwise the same file as
  the docker one. Note
  `sensinact.json` configures `sensinact.northbound.rest`, but `launch.bndrun` carries no
  `…northbound.rest` bundle, so that config is inert and `/event/rest/sensinact/**` answers the
  SensorThings 500 described below, not a provider list.
  It also feeds **two** EObject registries from the Atlas:
  `sensinact-mappings` from the `sensinactmapping` atlas registry (key `mid`) and
  `sensinact-profiles` from `sensinactprofile` (key `profileId`) — the profiles registry is not
  optional, since a mapping whose profile cannot be resolved is skipped entirely.
- `eventatlas.runtime_docker.bndrun` — self-contained image runtime: engine + gateway +
  northbound REST + the SensorThings v1.1 REST gateway and MQTT broker; mappings/profiles read
  from XMI files under `/opt/eventatlas/runtime` **and** optionally from a Model Atlas; no
  simulator. All REST bases live under `/event/rest` (`…/sensinact`, `…/v1.1`) because
  `sensinact.json` configures a named Felix HTTP whiteboard on context path `event/` plus a
  Jersey whiteboard at `rest`; the bndrun sets `org.osgi.service.http.port=-1` so the default
  HTTP service does not compete for 8080. Ports, endpoints and the `$[env:…]` variables are
  documented in `docker/eventatlas/README.md`.
- **The SensorThings REST application owns the Jakarta-RS whiteboard root.** It declares no
  application base (its resources carry `@Path("/v1.1/…")` themselves), so it sits at
  `/event/rest` and every path there that no other application claims becomes a SensorThings
  404 which cannot serialize its own `ErrorResponse` → HTTP 500 "Request failed." rather than a
  404. **A new `@JakartarsResource` therefore needs its own application**: without an
  `osgi.jakartars.application.select` it joins the whiteboard's default application, which the
  SensorThings application shadows, and is never invoked. `PayloadIngestApplication`
  (`…rest.southbound.adapter`, base `ingest`, name `event-atlas-ingest`, config pid
  `event.atlas.southbound.rest`) is the pattern to copy — it is what keeps
  `POST <whiteboard base>/ingest/{channel}` reachable.
- Gradle does **not** forward stdin to the launcher; for an interactive Gogo shell use
  `export.launch` and run the resulting `generated/distributions/executable/launch.jar` directly.
- **The bnd resolver only sees package requirements, not DS service references** — that is why
  `org.apache.aries.typedevent.bus` is listed in `-runrequires` by hand; without it the gateway
  resolves but never activates.
- **Every `FileEObjectProvider` configuration carries `required.nsuris`, and it is
  load-bearing.** The provider walks its locations **once**, at activation, so without the gate it
  can read its XMIs before the bundle carrying their metamodel has registered its EPackage, and the
  content is lost until the next restart: every file skipped with `PackageNotFoundException` and the
  registry publishing `0 entries`. Reproduced 2026-12-01 in the exported docker runtime,
  consistently, with the provider configured from the bundle as well as from a mounted file — with
  the DCAT example *and* with `deployment-history-tuning.xmi`, so file mode simply did not work.
  The gate is the fix emf.osgi shipped that same day
  (`org.eclipse.fennec.emf.osgi.eobject.registry` 1.1.0.202612011034, build 34): the provider holds
  a dynamic `0..n` reference to `EPackage` and loads once every listed nsURI is registered,
  logging `every required EPackage […] is registered - loading now`. Gate each provider on the
  metamodel of the documents it reads — the deployment nsURI for the deployment directory, the
  mapping nsURI for mappings *and* profiles (a `MappingProfile` is in the mapping metamodel). An
  nsURI that never registers means that provider never loads, so do not list a domain model a
  file-mode runtime may not carry. `AtlasEObjectProvider` has had the same gate all along.
  **A `-runstartlevel` block was the interim workaround and is gone** (removed 2026-12-01, once
  the gate was verified): a run with neither start levels nor an ordering trick reports
  `initial load complete (1 entries)` and publishes to DCAT. A new runtime bndrun therefore needs
  no start levels — it needs its file providers gated.
- **All three bndruns blacklist `org.apache.aries.spifly.dynamic.framework.extension`.** The
  framework-extension spifly variant breaks the typed-event bus at startup ("Weaving hook
  failed") and the SensiNact `GatewayThread` never activates. Keep the classic
  `spifly.dynamic.bundle`.
- **JSON payloads need the EMF codec in the runbundles.** `PayloadIngest` picks the EMF
  resource factory by file extension, and EMF answers an unknown extension with its wildcard
  (`*`) factory — XMI in a Fennec runtime — so before the codec was added every JSON payload
  died in a SAX parser with `Content is not allowed in prolog` (issue #17). All three bndruns
  now require `org.eclipse.fennec.codec` by identity (it drags in `…codec.api`,
  `…codec.metadata` and `org.eclipse.fennec.emf.osgi.metadata`), which is what makes a JSON
  channel a *resolve-time* guarantee rather than a runtime surprise. `JsonPayloadIngestTest`
  (OSGi, with `data/dragino-example.json`) is the regression guard; `PayloadIngestImpl` now
  also reports a missing factory as `FORMAT_UNSUPPORTED` (HTTP 501) instead of parsing on.
- **A JSON channel can declare the type it receives: `codec.rootType` on
  `event.atlas.southbound.ingest`** (since 2026-10-23), entries
  `<source filter>=<nsURI>#//EClass` matched against the ingest source (`rest/<channel>`, or
  the MQTT topic), first match wins. **Since 2026-11-17 the filter is a real MQTT topic
  filter**, read by `SourceFilter` in `…event.atlas.mapping` - the runtime's one answer to
  "does this source match this pattern", shared with the mapping selector so a filter pasted
  from a broker configuration means the same in both. `+` is one level, `#` is the remainder
  and only the last level (`a/#` matches `a` too), and **`*` is an ordinary character now**:
  it used to mean "any text", it is legal MQTT so it still compiles, and an entry carrying one
  is therefore warned about at activation instead of silently matching nothing. A filter that
  does not parse is reported and ignored - one entry, not the channel. It exists because the codec
  resolves a JSON root type from **one** discriminator path per runtime
  (`TypeDiscriminatorRegistry`, `getAnyDiscriminatorPath`), which a family whose payloads carry
  no stable value anywhere cannot answer — a ChirpStack uplink's `deduplicationId` is a fresh
  UUID, and `jena-sensors` discriminates on exactly that. The hint is a **fallback**: the
  discriminator still runs first, so one topic can carry several message types of the same
  family and each is read as its own class. `PayloadIngestImpl` resolves the class against the
  **resource set's package registry** and hands the codec an `EClass` instance, not the string:
  the codec resolves a string through the metadata index, which keys a class by
  `EcoreUtil.getURI` — the *document* URI for a model loaded from an `.ecore`, not its nsURI, so
  a dynamically delivered model would never be found. An unresolvable entry is warned about once
  and ignored. See `docs/json-southbound-typing.md`.
- **History is two bundles now: a storage backend plus an engine.** Since the gateway's history
  rework (PR #758, merged 2026-09-07) `…southbound.history.timescale-provider` only *stores and
  queries*; `…southbound.history.history-core` is the engine that subscribes a backend to the
  twin's update notifications, publishes the `HistoryProvider` service and a bit-identical legacy
  ACT facade, and owns the historization-filter and housekeeping factory PIDs. **Both bndruns
  require both**, and `history-core` is listed **by identity** because it exports no packages —
  the resolver would never pull it in. The backend on its own would silently store nothing, since
  the event wiring moved into the engine.
  - Third-party deps come from `central.mvn`: `org.postgresql.jdbc` (42.7.13), the two Aries
    `tx-control` bundles and `org.osgi.service.jdbc`. They used to be duplicated in
    `cnf/ext/sensinact.maven` at postgresql 42.7.3 — removed on 2026-09-10, because the Eclipse
    SensiNact repos do not host third-party artifacts and an entry there resolves only out of a
    developer's `~/.m2` (trap 2 below). The rework also pulls in
    `…filters.resource.selector(.impl)` as a *real* package requirement, so those two stopped
    being incidental runbundles.
  - `configs/timescale.json` in the two config bundles is still the on/off switch: the store's
    component is `configuration-policy=require` (verified against the shipped DS metadata), the
    PID `sensinact.history.timescale` and every key are unchanged, and `max.page.size` (default
    10000) is new. With a database it creates the schema and records; with none it stays inactive
    and silent (the failure only reaches the OSGi log service, so `scr:list` is where an empty
    history shows up). Its `provider` name must match `history.provider` in `sensinact.json` —
    both are `brokerHistory`.
  - **What changed underneath, and it closes issue #31:** one table (`sensinact.history`) with a
    kind discriminator instead of three, exact `NUMERIC` values plus the Java type, JSONB for any
    GeoJSON object. PostGIS is no longer required and the TimescaleDB extension is *optional* —
    hypertable + `time_bucket` when present, `date_bin` on plain PostgreSQL 14+. An existing
    three-table database is **migrated on first start**: rows are copied over and
    `numeric_data`/`text_data`/`geo_data` are renamed `*_migrated`, not dropped. Verify, then drop
    them yourself.
  - **SensorThings now pushes `$top`/`$skip`/`$orderby` and reducible `$filter`s into SQL.** One
    behaviour change to know: paginated Observation/HistoricalLocation requests page over the
    *full* dataset from its start, where they used to page inside a window of the newest
    `history.results.max` values. Requests that still fall back to in-memory evaluation (`or`,
    functions, string comparisons) keep the old windowed behaviour.
  - **`sensinact.history.filter` and `sensinact.history.housekeeping` are new factory PIDs, and
    no configurator JSON here writes them** — they belong to the deployment model (see below),
    which is what makes `model/examples/deployment-history-tuning.xmi` a migration step that
    collides with nothing. Note the engine's unset sentinel for `keep.count` and `max.delete` is
    **`-1`**: a literal `0` would mean "keep no values", i.e. delete the table on the next run.
  - `history-inmemory` (PID `sensinact.history.inmemory`) is indexed but deployed by no bndrun
    here — history without a database, for tests and demos.
- **Docker config is a bundle, and the DCAT portal client is a mounted file.** The runtime
  wiring is baked into `…mapping.docker.config`. A mounted `configurator.initial` file *does*
  work — verified 2026-12-01 against the exported runtime jar (Felix 7.0.5, configurator 1.0.18),
  with and without `/* … */` comments; the older note here claiming it fails with "Invalid JSON"
  was wrong. That pass is applied **before the model bundles register their EPackages**, which
  used to make it unfit for the wiring; with `required.nsuris` on the file provider it no longer
  is — a mounted, gated `FileEObjectProvider~deployment` loads correctly (measured the same day,
  against the unmodified export). The split stands on what belongs in an image rather than on
  that hazard: mount only what carries no EMF — the `org.eclipse.fennec.dcat.atlas.client`
  factory configuration, which is a portal address plus credentials and therefore has no business
  in an image. `docker/eventatlas/dcat/load/dcatclient.json` is the file to copy; data.atlas
  splits it the same way. See `docker/eventatlas/README.md` for the local image build and the
  `content/` layout.

## The deployment model (optional, additive)

A deployment can be described as a model instead of forty environment variables:
`…event.atlas.deployment` carries `model/event-atlas-deployment.ecore` (nsURI
`https://fennec.eclipse.org/event.atlas/deployment/1.0`, generated package
`org.eclipse.fennec.event.atlas.model.deployment`) and the `DeploymentConfigurator` that applies an
`EventAtlasDeployment` instance as ConfigAdmin configurations. The user-facing description is
**`docs/event-atlas-deployment-model.md`** — read it before changing translation semantics.

- **Two rules make it safe, and both are structural.** An **absent section emits nothing**, so a
  runtime keeps every setting the model does not mention and can migrate one concern at a time.
  And **a PID has exactly one writer**: every configuration is stamped
  `event.atlas.deployment.owner=<deploymentId>`, and a PID that already exists *without* that stamp
  — i.e. one a configurator JSON bundle owns — is left alone with a warning naming it. Applying
  `model/examples/deployment-docker.xmi` to the shipped image therefore changes nothing until the
  matching JSON blocks are deleted, which is what makes the migration reversible.
  **A factory instance name comes from the model** (a broker's `id`, a channel's or filter's
  `name`), so a shipped JSON block whose instance name differs from the `id`/`name` property it
  carries is a *different* PID: the guard never sees it and both configurations end up active — for
  MQTT, one ingest per client. `docker.config`'s three MQTT instances were renamed to match on
  2026-09-15 for exactly that reason, and `ShippedConfigOverlapTest` now reads the shipped JSONs and
  fails if the example would create a PID rather than claim it.
- **The model arrives as EObject registry content**, registry `event-atlas-deployment`, keyed by
  `deploymentId` — the same mechanism as mappings and profiles, so a `FileEObjectProvider` (both
  config bundles declare one; the docker image reads `/opt/eventatlas/runtime/deployment`) or an
  `AtlasEObjectProvider` can feed it. Registry callbacks run under the registry's lock, so the
  configurator applies on a single-threaded executor: a ConfigAdmin update reactivates components
  and must not run under that lock.
- **`DeploymentPlanner` is pure and is where the semantics live**; the component only decides when
  to write. That split is what makes `DeploymentPlannerTest` able to pin every refusal without a
  framework. Refusals are collected, not thrown — a wrong section does not stop the others.
- **`storage` under `history` is deliberately optional.** A `<history>` with only `filters` and
  `housekeeping` claims just the two factory PIDs the history rework added, which no JSON file here
  writes — the smallest migration step, shipped as `deployment-history-tuning.xmi`.
- **No attribute can hold a secret, and that is structural.** `MqttBroker.passwordVariable` /
  `TimescaleStorage.passwordVariable` name an environment *variable*, emitted as
  `$[env:NAME;default=]`. A deployment model is content: stored in a Model Atlas it is as readable
  as everything else there, and a Model Atlas is commonly fronted with public reads and
  authenticated writes only (on `modelatlas.cloud`, route 8 serves every GET unauthenticated) — so
  a password attribute would be a password on the open web. The indirection works because the Felix
  interpolation plugin is an OSGi `ConfigurationPlugin`, which CM invokes on *delivery to the target
  service*, not at creation, so an API-written value is interpolated like a configurator-JSON one.
  data.atlas reached the same conclusion and keeps its JDBC credential in a Configurator resource.
- **File mode and Model Atlas mode are one bundle and one image**, because the configurator consumes
  the `event-atlas-deployment` *registry* rather than fetching for itself: `FileEObjectProvider~deployment`
  seeds it, `AtlasEObjectProvider~deployment` syncs on top, and the docker `config.json` declares
  both (inert until the Atlas actually has the registry). data.atlas needs `runtime.config` vs
  `runtime.config.atlas` and two image tags for the same capability because its bootstrap component
  differs per source. A deployment can share an
  existing Atlas registry when that registry is rooted at `Ecore#//EObject` (a registry pinned to a
  concrete type cannot hold one — `sensinactmapping` pins `ProviderMapping`); sharing wants
  `object.ids` set, or the provider loads every object and warns once per pass per foreign one it
  cannot key. The metamodel must be seeded as a schema in every stage the object passes through,
  because the Atlas deserializes the instance server-side. Never seed one `deploymentId` into both
  sources.
- **No `java.time` type belongs in either metamodel — `EDuration` and `EInstant` are `String`s.**
  A GenModel `create`/`convert` body is applied at *code generation* time, so it only ever reaches
  the generated factory; a Model Atlas loads a registered `.ecore` **dynamically** and runs the
  reflective `EFactoryImpl.createFromString`, which needs a `valueOf(String)` or a `String`
  constructor that neither `Duration` nor `Instant` has. Typed as `Duration`, every
  `EventAtlasDeployment` carrying one was rejected at upload with `The value 'PT10M' is invalid` —
  i.e. the model was unusable in the store it exists to be deployed from, and *silently*, because
  the configurator is fail-soft and the runtime just keeps its baked-in configuration (issue #61,
  fixed 2026-09-16). Both datatypes now carry the ISO-8601 literal as a `String` and it is parsed
  where it is consumed: `DeploymentPlanner.duration` (an unparseable literal is a collected
  refusal that skips that filter or policy) and `ValueMapperImpl.extractTimestamp`.
  `DynamicDeploymentPackageTest` and `DynamicMappingPackageTest` load against a package built from
  the `.ecore` alone and are the guards — both fail with the original datatypes.
- **The `generate` task's up-to-date check does not notice an `.ecore`-only edit.** It appears to
  regenerate and silently does not; force it with
  `./gradlew :org.eclipse.fennec.event.atlas.deployment:generate --rerun-tasks`. The `.genmodel` is
  mechanically derived from the `.ecore`, so a new classifier needs its `genClasses`/`genFeatures`
  entry too. As with the mapping metamodel: never hand-edit `src-gen`, and **ask the user** before
  changing the `.ecore`/`.genmodel`.
- **`DcatPublication` is not a class of the deployment metamodel - it comes from the shared atlas
  configuration model.** Since 2026-12-03 (fennec.models#36) the `.ecore` references
  `https://eclipse.org/fennec/atlas/configuration/1.0.0#//DcatPublication` and the genmodel names
  the shared genmodel in `usedGenPackages`; until then the class was a hand-kept mirror of the
  data.atlas one. Java code imports `org.eclipse.fennec.atlas.configuration.DcatPublication` and
  creates one through `AtlasConfigFactory`. The bundle
  `org.eclipse.fennec.atlas.configuration.model` is in `central.mvn` and, through the deployment
  bundle's import, in the `launch` and docker `-runbundles`. Existing deployment XMIs are
  unaffected (`publications` carries no `xsi:type`), but **a Model Atlas now needs two schemas
  seeded**, the deployment metamodel and the shared one. `DynamicDeploymentPackageTest` loads the
  DCAT example against the `.ecore` alone with the shared package registered and is the guard.
  Everything else the two models overlap in (`MqttBroker`, `PayloadFormat`, `codecTypeMapId`,
  `TimescaleStorage`) is still local here.
- **The publication sections write nothing, and that is what makes them additive.**
  `publications` / `interfaces` / `datasets` are read by `…event.atlas.publication.dcat`, a second
  listener on the same registry, so adding them to a model that already configures a runtime
  cannot collide with anything. Publication is opt-in per element: an interface or a dataset is
  published only where it references a `DcatPublication`. **The sections describe the northbound
  interfaces, they do not configure them** — SensorThings REST, the SensorThings MQTT broker and
  northbound REST are still switched on by `configs/sensinact.json`, and an interface declared
  here that the runtime does not serve is advertised and answers nothing. Two settings stay out of
  the model: `public.base.url` on `event.atlas.publication.dcat` (a runtime behind a proxy cannot
  know its own public address) and the portal itself, the `org.eclipse.fennec.dcat.atlas.client`
  factory configuration, which is mounted. **A derived endpoint URL needs an `<http>` section, and
  an `<http>` section claims `org.apache.felix.http~<whiteboardName>`** — a PID
  `configs/sensinact.json` already owns, so in a shipped runtime the guard refuses it and the
  derived URL never arrives. `model/examples/deployment-dcat-publication.xmi` therefore declares
  every `endpointUrl` and claims no configuration at all, which `ExampleDeploymentTest` pins
  (`plan.records()` is empty) and `ExamplePublicationTest` plans with an *empty* public base URL.
  The user-facing description is `docs/event-atlas-deployment-model.md`, section
  "Publishing to a DCAT catalogue".
- **A restart reclaims what a previous run published, and the identity comes from the portal.**
  `DcatPublicationConfigurator` keeps what it published in memory, so a restart would otherwise
  reconcile only against the current model and leave an entry the model dropped while the runtime
  was down in the catalogue for ever. The portal is asked instead: it stamps every entry with the
  identity of the system that created it. **That identity is configured in exactly one place** —
  `caller.system` on the mounted `org.eclipse.fennec.dcat.atlas.client` configuration — because
  the handler asks `GET /whoami` which caller the portal makes of the client rather than carrying
  a copy. The copy is what the handler had until 2026-12-01 (`managed.by`, now gone): a value that
  disagreed with the client's asked for an identity nothing carried and found nothing, which looks
  exactly like a runtime that has published nothing yet. Asking also survives a gateway in front
  of the portal, which is allowed to overwrite the header the identity travels in. Two answers
  leave nothing to sweep and are logged rather than retried, because neither can change while the
  component runs: *no identity* (no `caller.system`, or a header this portal does not read — the
  writes were never stamped) and *no `/whoami`* (the portal predates the endpoint). The pass runs
  **once per start**, `reclaim.delay.ms` after activation, because the registry delivers
  deployments one at a time and has no initial-load signal; a deployment slower than that is
  deleted and then published again by its own sync, which is why the delay is a knob and not a
  guess. A pass that cannot reach every portal does nothing and retries. One identity per
  publishing runtime: two runtimes sharing a `caller.system` each delete the other's entries.
  Verified 2026-12-01 against a portal built from the dcat.atlas working tree — a shrunken model's
  `sensorthings-mqtt` was deleted on the next start while an entry managed by nobody was left
  alone. **This needs a dcat.atlas newer than the `1.0.0.202611301016` snapshot on both ends**:
  `caller.system`, `whoami()` and `idsManagedBy(collection)` on the client, and, on the portal,
  `GET /whoami` plus the `managedBy` query parameter on the collection listings — an older portal
  answers that filtered listing with the whole collection. **Both ends have been published since
  2026-12-02**, from dcat.atlas PR #87 on `snapshot`: the client bundles as
  `1.0.0.202612021215-SNAPSHOT` (build 25 on Central Snapshots), which is what the `central.mvn`
  entries resolve to, and the portal as `eclipsefennec/dcat.atlas:1.0.0.202612021215-SNAPSHOT`,
  which `:snapshot` now points at. That retired the three local client builds `cnf/local` carried
  for a day; verifying a reclaim no longer needs a portal built from a working tree.
- **Every `-generate` instruction pins `lineEndings=lf`.** `src-gen` is committed with LF, and the
  emf.osgi codegen defaults to the *platform* line separator, so without it a Windows build
  rewrote all 189 generated files with CRLF (first seen with the emf.osgi `1.1.0` snapshot of
  2026-10-02). A new generated project needs the attribute too.

## Model inference (optional, off unless configured)

Unknown payloads can be turned into a **reviewed model draft** instead of being dropped. Nothing
about it is mandatory: a runtime without these bundles, or with inference switched off, ingests
exactly as before. The chain, one issue per link (#27 → #30):

```
PayloadIngest ──UnknownModelHandler──▶ PayloadSampleCollector ──PayloadSampleSetHandler──▶
    ModelInferenceService ──ChatCompletion──▶ BatchChatCompletionAdapter ──▶ BatchChatCompletionService
                                                                               + remote MCPEndpoint
```

**Two config switches turn it off, and they gate different costs.** Both default to off, so
deploying the bundles is safe — which is what lets the docker image ship them unconditionally
(`configs/inference.json`, `EVENTATLAS_INFERENCE_ENABLED` + `INFERENCE_NAMESPACE`).

- `enabled` on `event.atlas.southbound.sampling` gates **buffering**. Off, `PayloadSampleCollector`
  still registers as the `UnknownModelHandler` and declines each payload, so no window opens and
  no memory is held. `PayloadIngest`'s reference is dynamic, so flipping it takes effect on the
  next payload with no service churn.
- `namespace` on `event.atlas.model.inference` gates the **run**, which is what costs money. Blank
  (the default) means the service activates, logs that it has no namespace, and refuses every
  sample set. This one predates the docker work.

`enabled` true with a blank `namespace` is a deliberate state: payloads are sampled and the sets
dropped, so the log shows what *would* be inferred at no API cost. **That is exactly what
`local.config` ships**, since 2026-09-09: sampling on, `namespace` blank. `run.launch` serves an
open `POST /event/rest/ingest/{channel}` and `PARSE_ERROR` is one of the three outcomes offered
to inference, so a non-blank default there would have made any malformed local request cost
money on a machine that had merely exported `ANTHROPIC_API_KEY`. The namespace comes from
`secrets.bndrun` (`-DINFERENCE_NAMESPACE=…`) instead — creating that gitignored file is the
deliberate act that turns spending on. Note `ConfigurationPolicy` is
**`OPTIONAL`** on both components, so config *absence* is not the switch — the defaults are;
`REQUIRE` would have made the baked-in docker config pin inference permanently on.

**Unknown payloads are separated per channel, but the run budget is not.** The collector's window
key is `(source, namespaceUri, format)` — `source` being the concrete MQTT topic
(`MqttPayloadListener` passes the topic) or `rest/<channel>` — so two southbound adapters infer
two models independently, and `inFlight` is keyed by source so they run concurrently.
`RunRateLimiter`, though, holds **one** counter for the whole runtime: with
`maxRunsPerInterval=1` the first set to close in the interval takes the run and any other
channel's is refused *and discarded* (it releases its fingerprint claim, so that channel can
re-accumulate). Raise it to at least the number of distinct unknown families expected per
interval; the OCD default is 5, and both the docker and inference configs set 1 on purpose.

**There is no topic or channel filter for inference** — it consumes whatever the ingest channels
report as unknown, and only three outcomes reach it (`MODEL_UNKNOWN`, `EMPTY`, `PARSE_ERROR`;
not `NO_MAPPING`, `FORMAT_UNSUPPORTED` or `PUSH_FAILED`). The collector's `channels` property
looks like a filter but only overrides the per-channel close conditions. Since `PARSE_ERROR` is
in that set and the docker runtime serves `POST /event/rest/ingest/{channel}`, malformed input to
an open endpoint is also a trigger, bounded only by the run cap and the fingerprint dedup.

The agent behind the completion **authors and publishes the package itself**, through the
metamodel MCP server's tools; what returns is a receipt line. Nothing in this repository
registers an inferred package into a running framework — a draft is promoted by a human.

**Promoting it is not enough for a *running* runtime, though: the package arrives on the next
restart, not the next payload.** Verified end to end on 2026-09-01 (the test log is internal —
see the xdp documentation project). The Atlas client's `DriftWatcher` only refreshes entries it
already holds — `handleChangedNsUris` skips on `!held.contains(nsUri)`, `handleChangedObjects` on
`!anyHeld` — so a newly published nsURI is filtered out even though the scope's ETag moved and the
check fired. There is no polling counterpart for EPackages either: `EagerPrefetch` runs once at
activation. LAZY mode does not help, because a discriminator lookup
(`FeaturePathTypeResolver.scan`) searches *registered* packages and never asks for a specific
nsURI, so there is nothing for a lazy registry to resolve. Sketched as
`nsc/docs/issue-atlas-drift-ignores-new-packages.md`.

**Mappings are the exception, and that asymmetry is the useful part.**
`AtlasObjectSync.syncRegistry` re-runs `listObjectIds()` on every pass, so with
`refresh.interval.ms > 0` an Atlas-fed `ProviderMapping` added after start-up *is* discovered — no
restart. `inference.bndrun` now carries `org.eclipse.fennec.model.atlas.eobject.provider` and its
`AtlasEObjectProvider~jena` block for exactly this; a `FileEObjectProvider` cannot do it, because
it walks its directory once at activation and never again.

- **The four chat-completion bundles come from a Maven repo now.** Since
  2026-09-04 `eclipse-fennec/fennec-ai` publishes a snapshot, so the `LocalIndexedRepo` that used
  to carry local builds of the AI api/impl/models stopped carrying them, and `cnf/local` was
  deleted along with its `-plugin.0.Local` registration in `cnf/build.bnd`. Both came back on
  2026-09-26 for an unrelated bundle — see the SensiNact bullet under *Workspace & OSGi
  conventions* — so a local build shadowing a published artifact is again possible here; keep
  that directory empty of anything a repository can serve. They are declared in **`cnf/ext/nexus.maven`
  at `1.0.0-SNAPSHOT`** (so both bndruns' `-runbundles` name them `[1.0.0,1.0.1)`) and fetched by
  the `-plugin.6.nexus` repo in `cnf/ext/nexus.bnd` (`.6` because `fennec.bnd` already holds
  `.5.Central`).
  **They are published *only* to the DIM nexus** — `devel.data-in-motion.biz/nexus/repository/dim-snapshot`,
  anonymously readable. Not to Maven Central, and not to Sonatype's Central Snapshots either;
  both 404. So `nexus.bnd` is load-bearing rather than a convenience, and CI needs egress to that
  host for the bndrun re-resolve and the docker export. Beware bnd's cache sidecar in `~/.m2`
  when checking provenance: its `"uri"` field records the **first** URL of a comma-separated
  `snapshotUrl` list, not the host the bytes came from, so it can name a URL that 404s — compare
  the recorded `sha_1` against the candidate hosts instead. Two sharper traps, both hit on
  2026-09-10: a local `mvn install` of the same snapshot **overwrites the jar without updating the
  sidecar**, so the sidecar can describe a completely different build than the file beside it; and
  the Gradle export task goes **UP-TO-DATE when `-runbundles` is unchanged**, so after a repository
  change it happily reuses a runtime jar built from the old configuration. `sha1sum` the bundle
  *inside* a freshly forced export (`--rerun-tasks`) rather than trusting either.
  `org.eclipse.fennec.mcp.endpoint` is unaffected: it resolves from
  `org.eclipse.fennec.mcp:org.eclipse.fennec.mcp.endpoint:0.1.0-SNAPSHOT` in `central.mvn`.
  `RemoteMCPEndpoint` (config `server.name` + `server.url`) is what makes a *remote* MCP
  deployment addressable, so no MCP **server** bundle is deployed here — that was the blocker
  recorded in #29.
- **The MCP server is reached by Anthropic, not by this runtime.** `ClaudeHelper` sends each
  endpoint as an `mcp_servers` entry of type `url` (beta `mcp-client-2025-11-20`), so the API
  connects to the MCP server from its own side. `server.url` therefore has to be **publicly
  reachable over HTTPS** — a localhost URL is never dialled from here and fails at request time —
  and `RemoteMCPEndpoint` never probes it, so a wrong URL first surfaces as a failed run. For a
  local test, tunnel the metamodel runtime's servlet (`emf.osgi-mcp`, port 8099) and use the
  tunnel's address.
- **No MCP SDK is deployed, and none is indexed.** Until `emf.osgi-mcp#31` the `MCPEndpoint` API
  shared a bundle with the MCP *server* API, so addressing a remote server dragged in `mcp-core`,
  `reactor-core` and `reactive-streams` — three bundles that did nothing here except carry a
  permanently `UNSATISFIED` `McpJsonDefaults` component. The split moved `MCPEndpoint` +
  `RemoteMCPEndpoint` into `org.eclipse.fennec.mcp.endpoint`, whose `Import-Package` is
  `java.lang` and nothing else. Both bndruns dropped all three (91 bundles in `inference.bndrun`,
  down from 94) and `central.mvn` no longer declares them.
- **A run goes through the *batch* API, and there is no other path.** Since 2026-10-12 (#75) the
  synchronous `ChatCompletionAdapter` is gone, so `BatchChatCompletionAdapter` is the only
  `ChatCompletion` in the workspace; it is `configuration-policy=require`, so an
  `event.atlas.model.inference.chat.batch` configuration is what *publishes* it, and a runtime
  without one reports every closed sample set as having no completion rather than spending on one
  that cannot finish. All three config bundles now carry that block, and `local.config` moved onto
  the batch path with it.
  The batch path needs two things a synchronous request did not, and both fail *after* the batch
  has been accepted, so a missing one burns a billed run, a rate-limiter token and a fingerprint
  claim (issue #68): `org.eclipse.fennec.codec.jsonschema` renders the request's
  output schema and is listed **by identity** in all three bndruns (nothing imports it as a
  package); and the provider host must
  be in `org.eclipse.fennec.emf.osgi.urihandler.http`'s `allowedHosts` — submitting a batch is an
  EMF Resource *save* and is ungated, while every status poll and the result fetch are *loads* and
  are blocked as SSRF. All three config bundles carry `["api.anthropic.com"]` as a literal, so
  repointing `ANTHROPIC_BATCH_URL` needs the bundle rebuilt.
  `BatchInferenceWiringTest` (in `…mapping.docker.config`) pins both against the shipped configs
  and the *resolved* `-runbundles`; its skip for a config bundle with no `ClaudeBatchMessageService`
  no longer fires for any of them. **`timeoutSeconds` on `event.atlas.model.inference` is the
  other thing the batch path changes**: a run is minutes, not seconds — `local.config`'s 600 would
  now cancel a run that was going to succeed, and it is 1800 there and 900 in the two others.
- **An unfinished turn is resumed, and "unfinished" is wider than "paused".** fennec-ai #14
  (taken up here on 2026-10-12, #75) added `isContinuable`, which also covers a turn cut at the
  `max.tokens` cap — the same state as a `pause_turn`, assistant content complete up to the cut,
  and resumable the same way; asking `isPaused` discarded those runs as failures. It also added the
  four-argument `continueMessageBatch(next, previous, result, customId)`, and **the `previous` is
  not optional for a caller that rebuilds the batch each round**: a continuation opens with the
  result of the tool use that ended the previous turn and the provider requires that tool use to be
  in the *same* request, so from the second continuation on — reachable at the default
  `maxContinuations` of 2 — a prompt-only batch is rejected for an unexpected `tool_use_id`, after
  billing. The messages accumulate from `previous`; model, tools and in particular the MCP
  authorization token come from `next`, because a credential has to be minted rather than replayed
  from a batch that may be hours old.
- **Credentials come from the environment**, never from a config file: `api.key` is
  `$[env:ANTHROPIC_API_KEY]`, interpolated at configuration delivery by
  `org.apache.felix.configadmin.plugin.interpolation` (already in the runtime, enabled through
  `felix.cm.config.plugins`). **An unset variable does not stop anything from starting**: the
  metatype's `required` is documentation, not enforcement, so `ClaudeBatchMessageService`
  activates and the first inference run fails at the provider. It surfaces as
  `IllegalStateException: Response object is not of expected type ClaudeResponse` — the client
  reports a non-2xx by failing to deserialize the body — which `BatchChatCompletionAdapter`
  rewrites to name `api.key` and `base.url`, and which lands as an `UNAVAILABLE` receipt that is
  not retried for `retryAfterUnavailableSeconds`. `download.file.folder` is where the batch's
  results file lands — without it the component does not activate.
  `max.tokens` must be raised well past the component's own 1024 default, which would truncate a
  turn that authors a package.
- **Local credentials go in `…mapping.runtime/secrets.bndrun`, which is gitignored.** It sets
  `-runvm.secrets: -DANTHROPIC_API_KEY=…` (and the endpoints), `launch.bndrun` pulls it in with
  an optional `-include: -secrets.bndrun`, and every value in `config.json` is read as
  `$[env:NAME;default=$[prop:NAME;default=…]]` — exported environment variable first, then the
  system property the bndrun set, then the file's own default. `secrets.bndrun.template` is the
  committed copy to start from; the same pattern (and the same gitignore) is used in
  `eclipse-fennec/nsc`. A checkout without the file resolves, launches and exports exactly as
  before, which is why the include is optional.
- **`namespace` is the only thing `event.atlas.model.inference` tells the agent, and it is a
  prefix.** The prompt names no model family, no annotation source and no tool — a prototype found
  all of those by discovery, and naming them suppressed the discovery that found them. The agent
  extends the prefix with a segment identifying the model it authored and reports the resulting
  nsURI in its receipt; handing the configured value over as the whole nsURI made it one slot for
  one model, so a second device family collided with the first. Nothing here says what the segment
  should be, for the same reason nothing names the tools. Both allow-lists on the MCP server
  (`EMFPackageRegistry.nsuri.allowlist`, `ModelAtlasPublisher.publish.nsuri.allowlist`) are
  prefix-shaped (`…/inferred*`) and need no change. `codec.typeMapId` on
  `event.atlas.southbound.ingest` is an *ingest-side* setting and is deliberately not mirrored
  into the inference configuration.

- **Leave `register.in.global.registry` at its default `false`, and carry no `nsuri.deny.list`.**
  All three config bundles used to set the mirror on plus a hand-maintained 17-entry deny-list;
  both came out on 2026-09-08, because they were one workaround for two upstream bugs that are
  now fixed. The mirror is an unconditional `EPackage.Registry.INSTANCE.put`
  (`RemoteEPackagePublisher.mirrorToGlobal`), and a scope inherits its parent `atlas` scope —
  whose listing carries the platform's own system packages — so an eager sweep replaced
  *generated* EPackages with *dynamic* ones (`Ecore`, the codec, `event.atlas/mapping/1.0`
  included) and generated code then died on its standard init:
  `ClassCastException: EFactoryImpl cannot be cast to ScopeApiFactory`. It was **order-dependent
  and so latent** — a factory's `<clinit>` runs once — which is why adding the Atlas EObject
  provider is what finally exposed it. Sketched as
  `nsc/docs/issue-atlas-global-registry-clobber.md`.
  - **fennec-codec #207** (published `0.1.0.202609080603-SNAPSHOT`) is why the mirror was ever
    needed: `TypeResolutionHelper` resolved an nsURI straight out of
    `EPackage.Registry.INSTANCE`, which is empty in a runtime that publishes its models through
    the metadata whiteboard. Type resolution now goes through the per-load `PackageResolver`, so
    with the mirror off nothing dynamic reaches the EMF singleton and the hazard is *removed*,
    not dodged.
  - **model.atlas `c37f91d`** (published 2026-09-07) replaces the deny-list: `LocalGeneratedPackages`
    reads the `org.eclipse.emf.ecore.generated_package` capability every generated model bundle
    carries, so local-first suppression sees what a bundle *declares* from the moment it is
    installed. It needs no maintenance and is not tied to a scope. The client snapshot the
    runtime resolves comes from `central.mvn` (`0.1.0.202610071121-SNAPSHOT` as of 2026-10-07,
    which also carries model.atlas #330 — a fetched schema binds a locally shipped package instead
    of an Atlas copy — and #347: every read of one stage binds one set of EPackage instances, and
    a read naming the final stage binds the stage-free ones, so the docker config's
    `eager.stages: release` no longer yields a second copy of each package. Before #347 a
    stage-explicit read fetched every referenced package anew); it carries `c37f91d`
    and `5f9401c` (#254, `include.atlas.scope` dropped as a property) — so no local build is
    involved any more; verify with the export, since a green resolve says nothing about
    provenance.
  - **The old check ("4 domain packages, not 21") is obsolete.** The deny-list blocked the whole
    inherited scope; `LocalGeneratedPackages` blocks only what the runtime itself declares, so
    the healthy number went *up*. `published N EPackage(s)` should equal the scope's final-stage
    nsURIs minus the runtime's own generated ones — for `inference.bndrun` on 2026-09-08 that is
    21 − 7 = **14**, and the 7 include `scope/api/1.0.0`, the one that used to blow up. To
    recompute N, diff `GET /atlas/rest/{scope}/schema/all` (`properties.nsUri` + `stage`) against
    the `generated_package` capabilities in the exported runtime jar — parse the manifest clause
    by clause, since Fennec-generated bundles put `uri=` *after* `class=`.
  - A missing `ClassCastException` is **no longer evidence** of anything: with the mirror off
    that clobber is structurally impossible. The suppression count is the evidence for `c37f91d`;
    a real ingest reporting `1 mapping(s) applied` is the evidence for #207 — that line is
    **`FINE` since #58**, so enable it for `…southbound.common.impl.PayloadIngestImpl` before
    looking for it; a working ingest is otherwise silent.
  - Verified end to end in `inference.bndrun` on 2026-09-08. `docker.config` and `local.config`
    are changed the same way but **not re-verified in their own runtimes**.
- **Reading the twin in `inference.bndrun` means the Gogo shell, and it needs two things.** That
  runtime deploys no northbound REST, no SensorThings and sets `org.osgi.service.http.port=-1`, so
  the twin is write-only over HTTP. Add `org.eclipse.sensinact.gateway.northbound.gogo-shell` *and*
  `"sensinact.session.manager": {"auth.policy": "ALLOW_ALL"}` — both deployed runtimes set that
  policy in their `sensinact.json`, and without it every command answers
  `NotPermittedException: The user <ANONYMOUS> …` **except `providers`, which silently returns
  empty**, because an unreadable provider is filtered out of the listing rather than reported. An
  empty `providers` is therefore not evidence that a mapping failed to apply.

### The MCP tool allow-list is task-scoped, and why

Scoping happens at **both** ends, and neither end is optional.

*Server side*: `server.url` points at `/mcp/inference`, the metamodel runtime's task-scoped
servlet, whose `inference_tool_provider` serves **20 tools** — discovery, authoring, validation,
register, publish (verified against the live server 2026-09-04; it was 21 before
`export_dataset` became `export_package`). The general-purpose `/mcp/emf` servlet on the same
runtime serves all 38.
Each servlet carries its own `server.instructions`, and `/mcp/inference`'s are written for this
task, which matters because the prompt here deliberately names no tool.

*Client side*: `mcp.tools.enabled` in `configs/config.json` repeats those 20 names, and it is
**mandatory, not an optimisation**. `ClaudeHelper` always builds the toolset with
`default_config {enabled:false}` and re-enables only what the array names, and
`ClaudeChatCompletionConfig` declares `String[] mcp_tools_enabled()` with *no default* — so
omitting the key disables every tool on the server and hands the agent nothing to call.

Between them: nothing exposed manages or deletes datasets beyond authoring, replays a recipe, or
unregisters a package, and nothing can promote a draft to a released stage. A name that drifts
out of the server's provider stops being callable rather than silently widening the surface.

**Drift is silent in both directions, so diff the two lists rather than trusting them.** On
2026-09-04 the allow-list still named `export_dataset`, which the server had renamed to
`export_package` — a dead entry that enables nothing and reports no error (the server's own
`create_epackage` description still referred to the old name too). Ask the running server and
compare; `/mcp/inference` needs the bearer token from `secrets.bndrun`, and answers
`401 Missing or invalid bearer token` without it:

```bash
TOK=$(grep -oP '(?<=-DMETAMODEL_MCP_TOKEN=)[^\s,\\]+' …/secrets.bndrun | head -1)
# POST initialize -> read the Mcp-Session-Id response header -> POST tools/list with it
# (responses are SSE: strip the leading `id: …` line before parsing the JSON)
```

The reason is cost, and it was measured on the prototype (same server, same prompt): a server's
tool definitions are re-sent on **every** turn, and a run is ~100 turns.

| exposed tools | request prefix | server's share |
|---|---:|---:|
| 38 (everything) | 47,368 tokens | 19,340 |
| 21 (task-scoped) | 40,344 tokens | 12,316 |

That is 36 % off the server's footprint and 15 % off the whole prefix; the runs also converged
faster (131 → 111 → 104 turns, $2.93 → $2.18 → $2.01).

**Where the saving comes from — measured 2026-08-28, no longer a caveat.** `enabled:false`
does keep a tool's **definition** out of the request prefix, so per-request filtering delivers
the saving on its own. Two otherwise-identical requests against `/mcp/inference` (same prompt,
same server, one `list_registry` call):

| `configs` entries with `enabled:true` | `usage.input_tokens` |
|---|---:|
| 1 (the other 20 left to `default_config {enabled:false}`) | 915 |
| 21 | 14,021 |

13,106 tokens for those 20 definitions, i.e. they are simply absent when disabled — `defer_loading`
turned out not to be the flag that matters. This closes the three-request experiment #30 asked
for. Pointing `server.url` at the task-scoped `/mcp/inference` is still worth doing (the server
cannot serve what it does not expose, and that servlet's `server.instructions` are written for
this task), but the prefix saving no longer depends on it.

**Anthropic rejects an unknown field in a toolset outright**, with a 400 rather than by ignoring
it: `tools.0.mcp_toolset.default_config.deferLoading: Extra inputs are not permitted`. So every
camelCase EAttribute in `claude-chat-completion.ecore`'s MCP types carries an ExtendedMetaData
`"name"` annotation giving its snake_case wire name (`mcpServerName` → `mcp_server_name`,
`defaultConfig` → `default_config`, `deferLoading` → `defer_loading`) — all present and correct.
Worth knowing because a request malformed this way fails as the usual
`IllegalStateException: Response object is not of expected type ClaudeResponse` → `UNAVAILABLE`
receipt, which names `api.key` and `base.url` and so points at the wrong thing entirely.

## The mapping domain (big picture)

The authoritative user-facing description is **`docs/sensinact-mapping-user-guide.md`** (644
lines, kept in sync with the metamodel — read it before changing mapping semantics).

**Metamodel** — `model/event-atlas-mapping.ecore` + `.genmodel`, EMF package
`org.eclipse.fennec.event.atlas.model.mapping`. Generated into `src-gen` by **bnd `-generate`**
(`generate=fennecEMF`) at build time — never hand-edit `src-gen`, and for `.ecore`/`.genmodel`
changes **ask the user** rather than writing model code.

Core concepts, all expressed as XMI instances of that metamodel:

- **`ProviderMapping`** — the root: `mid` (its registry key), which source `EClass`es it applies
  to (`providerClasses`), the provider `name`, `services` → `resources`, an `admin` service, an
  optional `profile`.
- **Feature paths** — the central mechanism: an ordered list of `EStructuralFeature`s (`href`s
  into the source `.ecore`) navigating from the source object to a value. Because the containing
  feature is the abstract `EStructuralFeature`, `featurePath` / `valueFeature` / `unitFeature` /
  admin `*Ref` entries **must** carry `xsi:type="ecore:EAttribute|EReference"`.
- **`MappingProfile`** — a reusable *target* structure several vendor mappings conform to
  (`providerStrategy` `SEPARATE` vs `UNIFIED`), keyed by `profileId`; the profile registry
  validates conformance against `required` / `expectedType` / `expectedUnit`.
- **Persistence rules** — `ChangeRule` subtypes (percentage / absolute / count / time-throttle)
  and `DeletionRule`, **contained** by the `ResourceMapping` or `ReferenceResourceBinding` that
  uses them. Since 2026-08-25 they are written inline, not shared by reference: a mapping
  carries its rules wherever it travels (a Model Atlas included), at the cost of editing a
  threshold in every copy. `PersistenceRuleRegistry` survives as a *catalogue* container —
  nothing reads it, and `model/examples/persistence-rules.xmi` says so; don't put it in a
  runtime's mappings directory. An old-style `href` to a rule in another document leaves an
  unresolved proxy whose parameters are all null; `ChangeRuleFilterImpl` detects that and pushes
  unfiltered with a warning rather than applying a zero threshold.
  A `ReferenceMapping` gives rules to its auto-generated resources through `bindings`
  (`ReferenceResourceBinding`: `attributes` — empty means all — plus `changeRule`,
  `deletionRule`, `unit`), resolved at registration time, nearest declaration winning over an
  inherited one. **The binding's rule must be `EcoreUtil.copy`-ed onto each generated resource**
  — containment allows one container, so assigning it would move it out of the binding and
  leave a single resource with a rule (guarded by `ChangeRuleFilterTest`).
  **`changeRule` elements need an `xsi:type`** — `ChangeRule` is abstract, so EMF has no class
  to instantiate without one, exactly like `featurePath`.
  **Change rules are enforced at ingest, deletion rules are still model-only.** The rules
  describe what the *history provider* should persist; until it can apply them itself,
  `ChangeRuleFilter` applies the change rules on the way into the twin — which also freezes the
  live value at the last accepted one (see below). The intended enforcement point, and why a
  transparent interceptor on SensiNact's fan-out typed-event bus cannot work, is in
  `docs/WP-SN-2-persistence-rules-plan.md`.
- **`collectionFilter` is implemented since 2026-10-23, and a filter that matches nothing is a
  skip.** The expression is `<dotted feature path>=<literal>`, evaluated on the collection
  *element* and compared as text (`key=line_5`, `value.line_number=5`); it beats
  `collectionIndex` wherever both are set, a malformed one is logged and leaves the index in
  charge (`CollectionFilter`). Two consequences are the point of the feature, both in
  `ValueMapperImpl`:
  a feature path may now **continue past a collection** — the selected element is navigated on,
  which is how `lines/value` reaches into an EMF map entry — and `getServiceSource` returns an
  empty optional when a filter matches nothing, which **skips that service** instead of failing
  the instance. An out-of-bounds `collectionIndex` stays an error, because that is a mapping
  that does not fit the payload at all; a filter matching nothing is a payload that does not
  carry this element. Without that asymmetry a device that splits one reading over several
  messages — four of nine counting lines per LoRaWAN uplink — would have every message rejected
  by the services whose line it did not carry. Guards: `CollectionFilterTest`,
  `FilteredServiceSourceTest`, `IotrafficMappingTest`.
- **A JSON object with per-item member names is an EMF map, and the engine reads one.** The
  codec deserializes it into a containment reference to a `java.util.Map$Entry` EClass
  (`EMapHelper`), whose entries are plain `EObject`s with a `key` and a `value` feature —
  `DynamicEObjectImpl.BasicEMapEntry` when the package was loaded from an `.ecore`, which is
  what a Model Atlas delivers. Nothing in the engine knows about maps: the filter navigates
  `key`/`value` like any other feature. `model/iotraffic.ecore` in the tests project is the
  worked case, documented in `docs/iotraffic-counter-example.md`.

## Runtime layering

Package `org.eclipse.fennec.event.atlas.mapping`, `@Export`ed via `package-info.java` (not
`Export-Package` in `bnd.bnd`).

**Mappings are content in an EObject registry, not OSGi services.** This is the single most
important thing to know, and the part that changed most recently:

- `ProviderMappingRegistryImpl` is an **`EObjectRegistryListener`** whiteboard service bound to
  the named emf.osgi registry **`sensinact-mappings`** (entry keys = the mapping's `mid`;
  override the registry via the `emf.eobject.registry.name` component property; config pid
  `sensinact.southbound.emf.mapping`). The registry replays its content on bind; the facade
  validates each entry, indexes it by `providerClasses` and builds the provider model in the
  twin. `MappingProfileRegistryImpl` does the same against **`sensinact-profiles`** (keys =
  `profileId`).
- **A mapping's `profile` reference is resolved through the profile registry.** `profile` is
  non-containment, i.e. a reference into another document, which a mapping delivered from a
  Model Atlas does not have (the atlas hands over standalone roots, and its fallback resolves
  *EPackages*, not instance documents). Since `MappingProfile.profileId` is an EMF ID, the
  proxy's URI fragment *is* the profile id, so `ProviderMappingRegistryImpl.validMapping` looks
  it up in `MappingProfileRegistry` and replaces the reference. A profile that cannot be found
  **skips the mapping** rather than registering it profile-less — the profile decides provider
  identity (`providerStrategy` `UNIFIED`), so carrying on would push data to the wrong provider.
  Storing a `MappingProfile` in a Model Atlas additionally needs its own atlas registry: the
  `sensinactmapping` registry pins `root.eclass.uri` to `ProviderMapping` (tracked in
  `eclipse-fennec/model.atlas`).
- **An update replaces the twin model, and the old mapping goes first.** `entryUpdated`
  unregisters the old mapping before registering the new one. The key *is* the `mid`, so both
  answer the same provider id — registering first made the old one's `deleteModel` delete the
  model the new one had just been mapped onto, and every payload then failed with "Failed to
  map instance to provider" until a restart (issue #63, fixed 2026-09-17). The order also
  makes the replacement real: `mapProvider` only ever adds to a model it finds, so a service
  the edit dropped would otherwise survive. `unregisterModelMapping` skips `deleteModel` while
  another registered mapping still answers the same provider id, which is what keeps a
  `UNIFIED` shared model alive. `MappingUpdateTest` is the guard.
- **Resources generated from a `ReferenceMapping` are expanded before anything reads them.**
  `ProviderModelSensinactMapper.registerModelMapping` runs `generateReferencedResources` first,
  so profile validation and the twin model both see `temporaryResources`; generation clears
  before regenerating, and is no longer hidden inside `mapService` (which only runs while the
  twin provider does not exist yet).
- **A resource's unit has two sources**, and `MappingAnnotations.effectiveUnit` is the only
  place that decides between them: the `unit` field first, then the `sensinact.mapping`
  annotation — which is how a domain `.ecore` supplies units for generated resources, since
  their annotations are copied off the source attribute. Both the twin metadata and profile
  validation go through it; reading only the field made every annotation-supplied unit look
  like a profile mismatch.
- Content reaches those registries through registry *providers*: emf.osgi's
  `FileEObjectProvider` for local XMI directories, `AtlasEObjectProvider` for a Model Atlas, or
  programmatically via `registerModelMapping` (what the OSGi tests do). See the two
  `configs/config.json` files for both wirings side by side.
- **`InstancePusher`** (`pushInstance(EObject)` → number of mappings applied) is the ingress for
  southbound connectors: receive a payload, deserialize it to an EObject, push. Lookup keys on
  **EClass identity**, so incoming instances must come from the same `EPackage` instance the
  mappings resolved their `providerClasses` against.
- **`ChangeRuleFilter`** (`ChangeRuleFilterImpl`, config pid
  `sensinact.mapping.changerule.filter`, `enabled=true` by default) is consulted by
  `ValueMapperImpl.mapSingleResource` immediately before `resource.setValue`, and drops a value
  its `ResourceMapping`'s `ChangeRule` rejects. It is *stateful* — last accepted value, its
  timestamp and a notification counter per `mappingMid/providerId/serviceName/resourceMid` —
  because a fresh `ValueMapperImpl` is created per push; comparisons are against the last
  *accepted* value, so a slow drift is not filtered away one step at a time, and the first value
  of a resource is always accepted. Time throttling measures the *payload's* timestamp, not
  arrival time. An inapplicable rule (numeric rule on a non-numeric resource) accepts and warns
  once rather than dropping. Wired optionally and dynamically into `InstancePusherImpl` (which
  passes it to `ValueMapperFactory.createValueMapper`) and into `ProviderMappingRegistryImpl`,
  which calls `reset(mid)` when a mapping is updated or removed so an edited rule starts from a
  clean baseline. Nothing in it touches sensinact types — the bundle must still resolve without
  the gateway. `enabled=false` restores unfiltered pushing.
- `ValueMapper` / `ValueMapperFactory` — the plain-Java engine face: `mapInstance` (update the
  twin), `mapResourceValues` (extract only), `validateInstance`. `ValueMapperImpl` (~1100 lines,
  package `…mapping.impl`) does path navigation, collection handling, type conversion, timestamp
  strategies, admin/location mapping.
- `ProviderModelSensinactMapper` — builds the provider model in the twin from a `ProviderMapping`
  (via its inner `Factory`, needs the profile registry).
- **`converters/` is the converter whiteboard** (since 2026-11-03, issue #91). `ValueConverter`
  (`Object convert(Object)`, selected by the `event.atlas.converter.id` service property) is the
  exported API; `converters/impl` holds `ValueConverterRegistryImpl` plus the two factory
  components that ship — `event.atlas.converter.linear` (`factor`/`offset`) and
  `event.atlas.converter.instant` (`pattern`), both `configuration-policy=require`, so a runtime
  that configures none publishes none. `ValueMapperImpl` applies the converter a `FeatureMapping`
  names *before* the value is read as the resource's `eType`, so a converter may change the type
  — which is why a scaled value needs a floating-point `eType`: `convertValue` hands a `Double` to
  `EcoreUtil.convertToString` for `EInt`, which throws, and the value is **dropped, not rounded**
  (`ScaledResourceValueTest` pins it). An unknown id passes the value through and logs once; a
  converter that throws or returns null drops it. The old dead `TypeConverter`/`TypeConverterRegistry`/
  `DateToInstantConverter` trio was deleted. `InstantConverter` is a plain class, not a component:
  a `TimestampMapping` uses it directly with the `hint` from the model, so a timestamp needs
  nothing deployed; the component wraps the same class for a resource value that holds a date.
- **`ResourceMapping.valueMapping` is the richer value source**, winning over `valueFeature` when
  both are set: a `ValueMapping` carries the path plus `collectionIndex`/`collectionFilter`, the
  `converterId`, and a constant `value` that answers when the path yields nothing (the same
  fallback shape `NameMapping.name` and `TimestampMapping.timestamp` already had). A constant is
  parsed with `EcoreUtil.createFromString`, not coerced, and is never run through a converter.
  The expander only emits a `valueMapping` on a generated resource when a
  `ReferenceResourceBinding.converterId` gives it something to carry, so existing generated output
  is unchanged.
- **`functions/` is the function whiteboard** (issue #91). `ValueFunction`
  (`Object apply(Object)`, selected by the `event.atlas.function.id` service property) is the
  exported API; `functions/impl` holds `ValueFunctionRegistryImpl`. A function is the *producer*:
  with no `featurePath` it is handed the whole source EObject, with one it is handed what that
  path found, and a `converterId` then post-processes the result. It is applied inside
  `getRawValue(EObject, FeatureMapping)`, so the value, the name and the timestamp paths all get
  it from one place. **An unknown function id produces nothing** (unlike an unknown converter id,
  which passes the value through), which leaves the mapping's own fallback — a name literal, a
  timestamp literal, a `ValueMapping` constant — to answer. The dead package-private
  `FunctionRegistryImpl` was deleted.
  - Watch the guard that caused the one bug here: `getNameMapping` and `extractTimestamp` used to
    call `getRawValue` **only when a feature path was set**, so a function-only mapping never
    reached it. Both now call it unconditionally and let `getRawValue` decide.
- **`expression` is OCL, and it is the first producer** (issue #91, 2026-11-04). The precedence
  inside `getRawValue` is `expression` → `functionId` → `featurePath`, and a `converterId`
  post-processes whichever won; the mapping's own literal (a `ValueMapping` constant, a
  `NameMapping` name, a `TimestampMapping` timestamp) answers when the producer yields nothing.
  A feature path beside an expression is **ignored, not a fallback** — it was replaced.
  - The engine declares `ExpressionEvaluator` (in `…mapping`, beside `ValueConverterRegistry`
    and `ValueFunctionRegistry`) and nothing else; `…event.atlas.mapping.ocl` is the only bundle
    that depends on m2x. Its `Import-Package` is EMF plus `m2x.ocl.api`, and it requires the
    `OclEngine` **service**, which is why every bndrun carrying it needs
    `-resolve.effective: active` — `test.bndrun` got that setting for exactly this reason, and
    without it the engine and parser resolve away silently and the service never appears.
  - **The engine caches a parse, but only a successful one.** `OclEngineImpl.parse` goes through
    the `OclExpressionCache`, so no per-payload parsing — a failure throws, though, so
    `OclExpressionEvaluator` keeps its own set of texts known not to parse.
  - **That set is keyed by the model *fingerprint*, not the nsURI** — `MetadataService
    .getPackageMetadata(EPackage)` → `PackageMetadata.getModelFingerprint()`, a canonical digest
    of the package content (`org.eclipse.fennec.emf.osgi.metadata`, already a runbundle
    everywhere here; the reference is OPTIONAL/DYNAMIC and falls back to the nsURI). Whether a
    text parses depends on the *content* of the package, so the fingerprint is the honest key:
    two copies of one nsURI that differ get their own verdict, identical copies share one, and a
    re-registered model is parsed again with **no restart**. It costs two map reads per
    evaluation, not a walk: `MetadataServiceImpl` memoizes the fingerprint per EPackage instance
    in a `WeakHashMap`. The one trap is that `getPackageMetadata(EPackage)` *builds and
    publishes* a metadata tree under its write lock for a package it does not know — bounded
    here, because only a package that already has a mapping ever reaches an expression.
  - Five bundles come in, not four: `m2x.ocl.{api,engine,model,parser}` **plus `m2x.unit`**.
    All from `fennecM2X.maven`, nothing added to `central.mvn`; antlr was already there for the
    SensorThings filter parser.
  - OCL `Real` is a `Double`, so an expression feeding an `EInt` resource hits the same drop
    `ScaledResourceValueTest` pins for converters.
- **A service can be named by the payload, and then one block can make several services**
  (issue #91 follow-up, 2026-11-04). `ServiceMapping` inherits `name : NameMapping` from
  `Mapping` and nothing read it; it is read now, but **only when it carries a producer** - an
  expression, a function or a feature path. A *constant* name stays a label and the `mid` still
  names the service, because every mapping in the repo fills that slot with a label beside a
  differing `mid` (`mid="co2"`, `<name name="CO2"/>`) and reading it would have renamed the
  services of all of them at once, twin ids, history rows and SensorThings ids with them.
  `ServiceNameMappingTest.constantName_usesTheMid` is the guard.
  - **One service per collection element follows from the same rule**: a produced name plus a
    source path that still holds a collection. A set of services needs a name for each, and only
    a producer can give one, so no flag and no `.ecore` change was needed. `collectionFilter`
    narrows the set first; a **non-zero** `collectionIndex` still selects one element, while a
    zero one cannot - EMF generates `eIsSet` as "differs from the default" and the default is 0,
    so an explicit `collectionIndex="0"` is invisible. That is also why the plain rule
    "a collection means one service each" was rejected: it would have silently turned
    `WeatherReportsProviderMapping.xmi`'s `reports[0]` service into one service per report.
  - **The model grows at push time.** `ValueMapperImpl` holds a `SensinactModelManager` (a new
    constructor and factory overload; `InstancePusherImpl` passes the one its command already
    receives) and calls `ProviderModelSensinactMapper.createServiceOn(model, mapping, name)` -
    the same code registration uses, so a service built from a payload carries the same resource
    types, units and metadata. A **statically** named service the twin does not carry is still a
    thrown error; a produced one that cannot be created is skipped with a warning, so the other
    services of that payload still land.
  - Proven end to end by `PayloadNamedServiceTest` (OSGi): the provider that registration
    built gains `r1`/`r2` when the first payload names them, a later payload adds `r3`/`r4` to
    the same provider, and a constant name still leaves the mid naming one service. Forcing the
    model never to grow fails three of its four tests.
  - Profile conformance is unaffected: `MappingProfileRegistryImpl` matches `ProfileService.serviceId`
    against the **mapping's** `mid`, which stays static, so `required`/`expectedType`/`expectedUnit`
    keep working. Cardinality is what a profile cannot express.
  - `ChangeRuleFilter.accept` already received `service.getName()`, so each service of a set
    always kept its own rule state; the parameter was named `serviceMid` and documented as a mid.
    It is `serviceName` now, and the mapper passes the name it resolved rather than what the twin
    echoes back. Guards: `ForEachServiceTest`, `ServiceNameMappingTest`.
- **The admin slots take a `FeatureMapping` since 2026-11-04** (issue #91 item 7, driven by the
  UDP exercise). `AdminMapping` gained `friendlyNameMapping`, `latitudeMapping`,
  `longitudeMapping` and `elevationMapping`, each an optional containment of the concrete
  `FeatureMapping` - so no `xsi:type` in the XMI - beside the existing bare `*Ref` paths. The
  `*Mapping` replaces its `*Ref` and the sibling constant answers when the producer yields
  nothing. `elevationMapping` is also the first time an elevation is read at all: `elevationRef`
  was never consulted by `mapLocation`. `adminValue` in `ValueMapperImpl` is the one place that
  decides. Guard: `AdminFeatureMappingTest`.
  - **The case is a value holding two numbers.** ILSA's position is `geoJson.bbox[0]`/`[1]`,
    one attribute of datatype `Array1D` (`java.lang.Double[]`), so no feature path and no
    `collectionIndex` reaches an element - `navigateFeaturePath` tests for a `java.util.List`.
    The OCL **standard library** cannot either - the array is one scalar to it, `->size()` is 1
    and `->at`/`->first`/`->flatten` are invalid
    (`OclExpressionEvaluatorTest.javaArrayDatatype_isNotACollection`). **A contributed
    `OclOperation` on the datatype can**, and then no converter is needed:
    `self.bbox.at(1)` answers 11.6 (`ContributedOperationTest`). One condition, and it is not
    the default: **`ocl.customOperationsEnabled` on PID `DefaultOclEngine`** must be `true`. One
    property is enough, because the engine propagates it into the default evaluation options.
    Every published `OclOperationProvider` binds (`cardinality="0..n"`), so contributions from
    several model bundles compose - **check the version before believing otherwise**: the
    `0.1.0-SNAPSHOT` engine still in `~/.m2` binds exactly one and ships a no-op placeholder,
    which is the shape m2x `9e8bfee` replaced on 2026-08-09. The bndruns pin `[0.1.1,0.1.2)`
    and have the fixed one. A converter remains the route that needs no runtime configuration.
    TrafiCam needs neither - its location is two plain attributes, which the old `*Ref` paths
    already read.
- **A resource's metadata can come from the payload since 2026-11-04** (issue #91 item 6).
  `MetadataMapping` was an empty EClass; it extends `FeatureMapping` and carries a `key` now,
  and `ResourceMapping.metadata` holds them. `extraMetadata` keeps the constants, written into
  the model once at registration; a `metadata` entry is read per push and calls
  `SensinactResource.setMetadataValue`, so it overwrites a constant of the same key. Two
  deliberate rules: a producer that yields nothing **leaves the entry alone** rather than
  unsetting it, and metadata is written **even when the change rule drops the value** - the rule
  describes the value's history, not its description. A metadata failure is logged and never
  fails the push. `mapResourceMetadata` runs before the value for exactly that reason, because
  the change-rule branch returns. Guard: `ResourceMetadataMappingTest`.
- **Every southbound payload arrives in a CloudEvents envelope since 2026-11-17** (#96, step 2
  of `xdp`'s `envelope-mapping-selection-plan.md`). `PayloadIngest.ingest` gained a fourth
  parameter, a `TransportContext` record carrying what only the adapter knows - the event
  `type` and the extension attributes (`mqtt.broker`/`mqtt.channel`, `rest.channel`) - and wraps
  every deserialized root in an `io.cloudevents.model.ce.CloudEvent` from `common.models`,
  filling `source` (the topic, or `rest/<channel>`), `dataschema` (`<nsURI>#//<EClass>`, built
  from the nsURI because `EcoreUtil.getURI` reports the *document* URI for a model loaded from
  one), `datacontenttype` (the format it was *read* as, not the hint it arrived with) and
  `time`. `InstancePusher.pushInstance(CloudEvent)` is the second entry point;
  `pushInstance(EObject)` delegates to it for a `CloudEvent`, because Java picks an overload
  statically. **Nothing reads the envelope yet** - an enveloped push still applies the mappings
  of `data.eClass()` - which is why `CloudEventIngestTest` has to read it through a
  `ValueFunction` standing in for the selector of #97.
  - **`type` is a deployment choice, and each adapter defaults its own.** The key is
    `cloudEvents.type` - the spelling `org.gecko.messaging` uses - but the defaults are
    `org.eclipse.fennec.event.atlas.{mqtt,rest}.message`, and the ingest's own fallback for a
    call with no transport context is `…event.atlas.message`. A shared default naming the
    messaging library was rejected: a posted payload and a published message are not the same
    occurrence, and a `type` selector should separate them without parsing the source. The key
    name is borrowed from a CloudEvents-aware messaging layer so a deployment never meets two
    spellings; **whether this repository ever adopts such a layer is open** - see the transport
    section of `xdp`'s `envelope-mapping-selection-plan.md`. If one is adopted, its own default
    would apply and the config bundles would have to set the key explicitly.
  - **A mapping can select on the envelope since 2026-11-17** (#97). `ProviderMapping.selector`
    is a containment of `MappingSelector` (`source` + `sourceExcludes`, both multi-valued, plus
    `type` and `dataschema`); `CompiledSelector` in `…mapping.impl` is the one place that
    decides, and `InstancePusherImpl.select` filters the candidate list the EClass lookup
    returned. Four rules, each of which prevents a silent failure:
    - **Every matching mapping applies; nothing is ranked.** A mapping without a selector keeps
      serving every message of its EClass, so a general mapping names the sites a specific one
      replaces with `sourceExcludes` - a topic filter is positive only and cannot say "except".
      "Most specific wins" was rejected: it breaks the compositional case a `UNIFIED` profile
      builds on. **This rule is under review** - with two or more selector-less mappings for
      one EClass, `sourceExcludes` scales with generals x exceptions and the generals may not
      be editable at all. Four options, with costs, in the *"should an enveloped message reach
      payload-rooted mappings at all?"* section of `xdp`'s `envelope-mapping-selection-plan.md`;
      nothing is implemented and the behaviour above stands.
    - **A selector never matches a push without an envelope**, so `pushInstance(EObject)`
      applies no mapping that carries one. Not a special case - there is nothing to match. Every
      mapping shipped here carries no selector, which is why the OSGi tests still push bare
      EObjects.
    - **An absent `dataschema` on the envelope is no match, not a wildcard.**
    - **An empty selector and a malformed filter are refused at registration**, by
      `ProviderMappingRegistryImpl.refusedSelector`, which also guards the programmatic
      `registerModelMapping`. An empty one would match every message *and* exclude the mapping
      from a bare push - one mapping behaving as two.
    The selector is compiled per push rather than cached: it is a split of one or two short
    filters against a gateway round trip, and a cache would have to be invalidated with the
    mapping. `InstancePusherImpl`'s "no mapping registered" line now distinguishes "none
    registered" from "none selected" - the two need different fixes and read alike otherwise.
  - **A mapping declares its own root, and `providerClasses` is the slot** (#97, 2026-11-17).
    A domain EClass roots it at the payload - every mapping that existed before, unchanged.
    `ce::CloudEvent` roots it at the **envelope**, so the topic is one feature path step
    (`CloudEvent/source`) and an adapter no longer has to copy a topic segment into a transient
    model attribute. `pushInstance(CloudEvent)` does **two** lookups -
    `getProviderMapping(data.eClass())` and `getProviderMapping(CLOUD_EVENT)` - and hands each
    mapping the root it declared, in one gateway pass (`RootedMapping`). `pushInstance(EObject)`
    builds no envelope, so an envelope-rooted mapping never fires on a programmatic push: one
    that builds a provider id out of a topic segment would otherwise write a nonsense name into
    the twin, silently, and the OSGi tests push bare EObjects.
    - **An envelope-rooted mapping without a selector is warned about at registration**, naming
      the mid (`ProviderMappingRegistryImpl.isEnvelopeRooted`), because saying `CloudEvent`
      claims every message of every model. Warned, not refused - a one-family runtime may want
      it, and the degradation is noise rather than corruption.
    - **Reading below `data` needs neither a cast nor a different mechanism**, and the plan
      was wrong about this (corrected 2026-11-17, with tests). `data` is typed `EObject`, so it
      declares no payload features - but it *is* a feature of `CloudEvent`, so a feature path
      crosses it by **naming it as the first step** and navigating on; `navigateFeaturePath`
      and `expandSources` are dynamic `eGet` loops that never consult a static type, so a
      `referencedResource` crosses it too and one block still makes one service per element.
      An expression needs no `oclAsType` either: m2x hands a property it cannot resolve
      statically to the evaluator, which looks it up on the **runtime** type
      (`strictPropertyResolution` is off, and `OclExpressionEvaluator` never sets it). The cast
      still works and is the explicit form, but it costs the package name of a foreign model.
      What *is* weaker below `data` is registration-time validation.
    - **The envelope's id attribute is `eventId`, not `id`.** Converting a mapping to an
      envelope root is therefore not a copy: `self.id…` stops parsing (logged, falls back to the
      literal), while `type`, `subject`, `time` and `source` parse *silently against the wrong
      object* - all four are plausible payload attribute names.
    - A feature path reaches the **whole** topic, never one segment, because `source` is a flat
      `EString`. A segment needs OCL string operations or a `ValueFunction`; there is no index.
    - `ProviderModelSensinactMapper.mapProvider` does `requireNonNull(adminMapping)` with no
      message, so a mapping without an `<admin>` fails registration with a bare NPE. Every
      mapping here carries one; an envelope-rooted one must too.
  - **The envelope joins the resource the payload was read from.** `data` is containment, so
    wrapping takes the root out of `resource.getContents()`; without the envelope in that
    resource `eResource()` goes null, an `href` in the payload stops resolving and the package
    registry an envelope-rooted OCL expression needs is gone.
  - **A project that merely *calls* `pushInstance` needs `io.cloudevents.model` on its
    `-buildpath`** - javac resolves an overload only when it can see every candidate
    (`…mapping.test.component` failed to compile on exactly this). The bytecode still names
    `pushInstance(EObject)`, so bnd computes no package import: only `…mapping` and
    `…southbound.common` import `io.cloudevents.model.ce` at runtime.
  - The bundle comes from the **`fennecEMFModels` library index** (`io.cloudevents.model`
    1.0.2-SNAPSHOT), not from a `central.mvn` pin, and is in all three bndruns' `-runbundles`.
    That makes it the third `-runbundles` entry reachable only through a library - see the trap
    under *Workspace & OSGi conventions*; one `central.mvn` line decouples it if that index ever
    goes missing.
- **`TimestampStrategy` is still not read by anything.** The user guide says so instead of
  documenting it as working.
- All twin interaction happens on the SensiNact **`GatewayThread`** (via
  `AbstractSensinactCommand`); tests follow the same pattern.
- `MappingConfigurator` is a **generated** DS component in `src-gen`, not hand-written code.

The mapping bundle declares `Import-Package: org.eclipse.sensinact.*;resolution:=optional` on
purpose: it doubles as the metamodel carrier, so runtimes that only *read* mapping XMIs (a Model
Atlas content source, say) must resolve it without the SensiNact gateway present. Keep that
optional-import trick intact when adding SensiNact dependencies.

**Where the models live** — `…mapping/model/` holds only the metamodel plus `examples/` and
`profiles/` (example mappings, battery/temperature/weather-station profiles). The *domain*
models being mapped (Dragino, EM310UDL, EcoWitt, DWD weather, LoRaWAN uplink, iotraffic) live
in `…mapping.tests/model/`, with matching payloads in `…mapping.tests/data/`. Whatever domain
EPackages a runtime maps must be registered in that runtime.

## Workspace & OSGi conventions

- **Two build systems, one tree.** Gradle (`build.gradle`, `settings.gradle`) and bnd (`cnf/`)
  operate over the same directories. `cnf/ext/fennec.bnd` is the additive bnd config; `build`,
  `docs`, `docs-site`, `docker` are excluded from bnd's project sweep via `bnd_exclude`.
- **Project coordinates are single-source in `gradle.properties`** (`github_org`,
  `github_repository=event.atlas`, `maven_group_id=org.eclipse.fennec.event.atlas`); bnd
  `-include`s the same file. Never hardcode them.
- **Runtime/OSGi dependencies come from Maven Central via bnd**, listed in `cnf/ext/central.mvn`
  — *not* Gradle. Gradle `dependencies` are test-only. Broader dependency sets are switched on
  through `-library:` in `fennec.bnd` (`fennec`, `fennecTest`, `fennecJacoco`, `fennecEMF`,
  `fennecM2X`, `fennecEMFModels`, `fennecCodec`);
  a project opts into a setup with e.g. `-library: enableEMF` / `enableOSGi-Test` in its own
  `bnd.bnd`. No project opts into `fennecM2X` — it is in the list purely because
  `fennecM2X.maven` is the only index naming `org.antlr:antlr4-runtime`; see the third
  `-runbundles` trap below. **There is no persistence library entry any more** (`fennecJPA`,
  renamed `fennecPersistence`/`fennecPersistenceTest` upstream on 2026-10-16): nothing here uses
  JPA, it was only ever carrying spifly and asm, and those are pinned in `central.mvn` directly
  since 2026-10-26. Prefer that shape — a `-library:` entry kept for two third-party bundles is
  a whole upstream workspace's release cadence in the resolve path.
- SensiNact itself (`org.eclipse.sensinact.gateway.*`) comes in through the dedicated
  `cnf/ext/sensinact.bnd` repo (index `sensinact.maven`, Eclipse sensinact snapshots). **The
  history rework needs a gateway snapshot from 2026-09-10 or later.** That deployment had been
  stalled since 2026-05-07 — `0.0.2-20260507.121009-170`, which carries no `history-core` at all —
  and was fixed on 2026-09-10; it now publishes the whole gateway at one timestamp
  (`0.0.2-20260910.130036-171`, verified from a pristine local repo), which is what the
  SensorThings bundles need: they bind the `HistoryProvider` service that only the reworked
  `history-api` exports. **The hazard is now a stale cache, not the repo** — an older snapshot
  resolves to a history backend with no engine, silently. Check provenance against a pristine
  local repo (`local=<tmpdir>` on the plugin), not against `~/.m2`.
  - **No gateway change is reachable through any repository, and `cnf/local` is the workaround.**
    `sensinact-snapshots` has been frozen at `0.0.2-20260910.130036` (manifest `Git-SHA`
    `9bab89a8`, 2026-09-08) since September, and the reason is not a stalled job: the gateway's
    `ci-build.yml` deploys to the **Sonatype Central snapshot repository** now, so
    `cnf/ext/sensinact.bnd` points at a repository the project no longer publishes to. The new
    target is not working either — its `Deploy SNAPSHOT` job fails with
    `401 Unauthorized` from `central.sonatype.com/repository/maven-snapshots/` on every master run
    since at least 2026-11-04, and nothing has ever landed there. So a merged gateway PR arrives
    nowhere, and `maven-metadata.xml` keeps getting a fresh `lastUpdated` with no build behind it:
    compare the `Git-SHA` in the jar against the commit you want, never the metadata. Repointing
    `sensinact.bnd` is worth doing only once Sonatype actually has content.
    `cnf/local` therefore carries three local builds — `…northbound.sensorthings.rest.gateway`
    (`0.0.2.202609240827`, gateway #769, since 2026-09-26) and the pair
    `…core.emf-api` + `…core.impl` (`0.0.2.202611300848`, gateway #817, since 2026-11-30) — and
    `cnf/build.bnd` registers the `LocalIndexedRepo`; `cnf/local/README.md` says when to delete
    each. **Override the narrowest set that resolves.** #817 moves
    `org.eclipse.sensinact.core.emf.{model,twin}` from 0.2.0 to 0.3.0, so its two bundles have to
    travel together, but every other published bundle imports those at `[0.2,1)` and is unaffected.
    Never take master as a whole: its `geo-json` (#765) imports `org.jspecify.annotations`, which
    no index here provides.
  - **Never `mvn install` the gateway into `~/.m2`.** It overwrites all 64 `0.0.2-SNAPSHOT` jars
    bnd reads without touching the `.jar.json` sidecars, so the cache serves a build it does not
    describe, local resolves stop matching CI, and with master's jspecify import they stop
    resolving at all (hit on 2026-09-26). Build the single module and copy its jar into
    `cnf/local` instead.
  `central.mvn` additionally carries the Model Atlas client bundles
  (`org.eclipse.fennec.model.atlas:…rest.client.* / scope.api / action.api / eobject.provider` —
  `action.api` was split out of the client in the 2026-09-25 snapshot and had to be indexed on
  2026-09-26, because `scope.api` imports it and the floating `0.1.0-SNAPSHOT` picked the new
  build up on its own, breaking every resolve until the index caught up) and every
  third-party bundle the northbound chain drags in: Jackson 3 (`tools.jackson.core:jackson-core`
  + `jackson-databind`, `jackson-jakarta-rs-*`, `jackson-module-jakarta-xmlbind-annotations`, all
  on one version, the one the `fennecCodec` library index carries for core/databind (3.3.0 as of
  2026-11-24) — 3.2 is a floor, the Fennec codec imports `tools.jackson.*` as `[3.2,4)`), Jackson 2 `jackson-core` for esri.geometry, Jackson 2 `jackson-annotations`
  **2.22** (Jackson 3 left `com.fasterxml.jackson.annotation` at 2.x and it is imported as
  `[2.21,3)` by the sensinact DTO bundles and `[2.22,3)` by the codec, so it does not track
  jackson-core's version), netty, and dropwizard `metrics-core`.
  `…model.atlas.eobject.provider` — the generic Model Atlas
  content source for the emf.osgi EObject registry — used to be a workspace project here; since
  2026-08-19 it lives in `eclipse-fennec/model.atlas` and both bndruns list it with a version
  range (`[0.1.0,0.1.1)`), *not* `version=snapshot`.
- **A new bundle is a new top-level directory with a `bnd.bnd`** — the bnd workspace plugin
  sweeps it into the Gradle graph automatically; the root build applies `java` + `jacoco` to
  every subproject.
- **A `-runbundles` entry only survives CI if some index can actually *fetch* it.** Three ways to
  get this wrong, all of which resolve fine locally (bnd uses `~/.m2` as a cache, and a
  developer machine has half of Maven Central in there) and then fail the CI export or
  re-resolve:
  1. the bsn is in **no index at all** — it resolved purely out of `~/.m2` (this is how the
     Jackson 3 core/databind and `jackson-annotations` entries slipped in);
  2. the coordinate is indexed in **`cnf/ext/sensinact.maven`, which pins third-party artifacts
     the Eclipse SensiNact repos do not host** (netty 4.1.9x, `metrics-core`, postgresql,
     tx-control) — `repo.eclipse.org/…/sensinact-{releases,snapshots}` 404s them;
  3. the only index naming it belongs to a **`-library:` setup whose backing snapshot has
     vanished**. `org.antlr.antlr4-runtime` (the SensorThings northbound filter parser's ANTLR
     runtime) is listed solely in `fennecM2X.maven`, which arrives inside
     `org.eclipse.fennec.m2x:org.eclipse.fennec.m2x.library.workspace`. On 2026-09-06 its
     `0.1.0-SNAPSHOT` 404'd on Sonatype's maven-snapshots, so a clean runner never expanded the
     library, its repo never registered and antlr was simply absent — while a developer machine
     kept resolving from the June expansion still sitting in `cnf/cache/7.4.0/expanded/` (whose
     `.receipt` names `~/.m2`, not a URL). It surfaced not as "Not found in […]" but as a
     *resolution* failure two hops from the cause:
     `sensorthings.rest.gateway cannot be resolved` ⇒ `ISensorthingsFilterParser` ⇒
     `org.antlr.v4.runtime [4.12,5) could not be provided`.
     Fixed upstream by `0.1.1-SNAPSHOT` (in `central.mvn` since the snapshot merge), which still
     carries antlr 4.13.2 — so antlr keeps coming from the library rather than being pinned
     here. That leaves it a single point of failure: if the same thing happens again, one
     `org.antlr:antlr4-runtime:4.13.2` line in `central.mvn` decouples it for good.

     **It happened again on 2026-10-23, and the library is gone now.** It was `fennecJPA`, and
     the project behind it was not abandoned - `eclipse-fennec/emf.persistence-jpa` is active and
     **renamed** it to `org.eclipse.fennec.persistence:org.eclipse.fennec.persistence.workspace.library`
     (`bnd.library=fennecPersistence`), with the test bundles split off into
     `…persistence.test.workspace.library` (`fennecPersistenceTest`). So a stale coordinate, not a
     dead project: the one `central.mvn` pinned **404s**, and a runner without a warm `cnf/cache`
     got no expansion. Nine `-runbundles` entries were reachable through its index and nowhere
     else - `org.apache.aries.spifly.dynamic.bundle` (the framework-extension variant is
     blacklisted everywhere here), the four asm bundles it needs (`asm.commons`, `asm.tree`,
     `asm.tree.analysis`, `asm.util`), and `junit-jupiter-params` + `org.osgi.test.{common,junit5}`
     for the test bndrun. Without spifly nothing provides
     `osgi.extender=osgi.serviceloader.{processor,registrar}`, which `slf4j.api` and
     `slf4j.simple` require — and the resolver reports that three hops away as
     `org.eclipse.sensinact.gateway.core.impl cannot be resolved`. Repointing the library fixed
     that instance; **dropping it entirely is the fix that holds** — all nine coordinates are in
     `central.mvn` at the versions the bndruns already name, and no workspace here needs the rest
     of a persistence stack.
     **The signature to recognise: two builds of the same commit disagree.** On PR #84's
     `c9228fb` the `push` build failed and the `pull_request` build five minutes later was green,
     because the latter restored a `cnf/cache` that still held the old expansion. That is this
     class of break, not a flaky test.
     **Reproducing one takes two removals, not one.** Deleting an expansion under
     `cnf/cache/<v>/expanded/` proves nothing, because bnd rebuilds it from the copy in `~/.m2`
     (the `.receipt` names `~/.m2`, not a URL). Move the artifact's directory under
     `~/.m2/repository` aside as well and the resolve fails exactly as CI does.
     **`assertj-core` has no bnd repo source any more** — it came from `fennecPersistenceTest`.
     The Gradle test classpath is unaffected (the root `build.gradle` pins it); a bnd
     `-testpath: assertj-core` in a project's `bnd.bnd` finds nothing, silently.

  **4. Central Snapshots purges a snapshot about 90 days after it was published, so a workspace
     that was green in the morning breaks in the afternoon with no commit in between.** On
     2026-12-01 `org.geckoprojects.libraries:io.grpc.{core,netty}:1.82.2-SNAPSHOT` (build 5,
     published 2026-09-01) started answering 404 there. The failure is raised while the repository
     index is read, so **every** bnd resolve in the workspace failed —
     `No metadata for revision …io.grpc.netty` — whatever the bndrun actually asked for. The DIM
     nexus still served it, so the two lines moved to `cnf/ext/nexus.maven`, exactly as
     `org.gecko.weather.model` did before them. Diagnose it with a HEAD request against both
     hosts: the error names the artifact, never the repository that lost it.

  For 1 and 2 the fix is the same: declare it in `central.mvn`, at the version the rest of that
  library family already uses. After changing a bndrun's `-runbundles`, cross-check every entry
  against the indexes rather than trusting a green local resolve.
- After bumping a library version in `central.mvn`, clear `cnf/cache/<bndversion>/expanded` so
  the new library content is unpacked.
- A resource-only config bundle is `-resourceonly: true` + `-includeresource:
  OSGI-INF/configurator/=configs/` + the configurator `Require-Capability` (copy
  `…local.config/bnd.bnd`).

## Docs site

VitePress site in `docs-site/`, **not** wired into Gradle. `docs/` (hand-written markdown) is the
source of truth; `docs-site/sync-guides.mjs` copies an **allowlist** (`docs-site/guides.mjs`:
`GUIDES`, `EXAMPLES`) into `docs-site/docs/{guides,examples}/` before each build, rewriting links
to non-published docs into GitHub blob URLs. The generated dirs are git-ignored. Build with
`cd docs-site && npm ci && npm run docs:build` (`docs:dev` for live preview).

## Branch flow & CI

PRs merge into **`snapshot`** (snapshot artifacts published from there); releases are cut from
the protected **`main`** branch. Workflows delegate to **SHA-pinned reusable workflows in
`eclipse-fennec/.github`**, except the repo-local container job:

- `build.yml` — `reusable-verify.yml` on PRs and every branch except `main`/`snapshot`; its
  `extra-gradle-tasks` re-resolve `launch.bndrun` and export the docker runtime jar, so a bndrun
  that no longer resolves fails the PR (with `gradle-parallel: false` — bnd resolve/export tasks
  are not parallel-safe).
- `snapshot.yml` / `release.yml` — `verify → release (do-release: false|true) → container + docs`,
  gated by `needs:`. The release job exports `eventatlas.runtime_docker.jar` **in the same build
  that publishes to Maven** and uploads it (plus the mapping bundle jar, for the version tag) as
  the `release-jars` artifact.
- `reusable-container.yml` (repo-local) — does *not* rebuild the jar; it downloads `release-jars`,
  reads `Bundle-Version` out of the mapping jar with the bnd CLI, stages `docker/eventatlas/content/`
  and pushes `docker.io/eclipsefennec/event.atlas` and `ghcr.io/eclipse-fennec/event.atlas`
  (amd64 + arm64/v8), tagged `snapshot`/`latest` plus that version. Needs the
  `DOCKER_USERNAME`/`DOCKER_API_TOKEN` secrets and `packages: write` (GHCR).
- `sbom.yml` — `./gradlew assemble sbom`, Trivy scan of the docker runtime's SBOM, bnd update
  reports in the job summary and the `sbom` artifact (kept 90 days); fails on fixable
  HIGH/CRITICAL. Runs on PRs, pushes to `main`/`snapshot` and weekly (Monday) on `snapshot`.
- `docs.yml` — `workflow_dispatch` only; plus `scorecard.yml` and `dependency-review.yml`.

Branch protection and secret scanning live in the EF-managed `eclipse-fennec/.eclipsefdn`
otterdog repo, not here.
