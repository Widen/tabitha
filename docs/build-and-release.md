# Build and release

## Build

Install the tools, then run the tests:

```sh
mise install
./gradlew check
```

`mise.toml` installs Corretto 21, which runs Gradle. The build compiles with a Java 8 toolchain, so the JARs run on Java
8 and later, and it runs the tests on Java 8. Gradle downloads a missing JDK.

The tests are Spock 1.1 specifications on Groovy 2.4, whose mocks fail on Java 21, so the build runs them only on Java
8.

Dependencies resolve from Maven Central, so building and testing need no credentials. `gradle.properties` holds the
version, which all modules share.

`./gradlew publishToMavenLocal` installs `tabitha-core`, `tabitha-delimited`, `tabitha-excel`, and `tabitha-json` in
`~/.m2/repository`, with their sources and Javadoc JARs. It signs the JARs when the signing properties in the next
section are set, and requires those properties for a version without `-SNAPSHOT`. `examples` and `tabitha-runner` are
not published; `./gradlew :tabitha-runner:shadowJar` builds the runner as one executable JAR.

## Release

A maintainer releases to Maven Central by hand through the [Central Portal](https://central.sonatype.com/), under the
verified `com.widen` namespace. The upload needs four Gradle project properties: the Portal user token as
`mavenCentralUsername` and `mavenCentralPassword`, and the ASCII-armored signing key and its passphrase as
`signingInMemoryKey` and `signingInMemoryKeyPassword`.

Widen keeps the token and the key in 1Password. drydock's `maven-central` profile reads them for each release and passes
them to Gradle, so they never reach a file; see its
[docs](https://github.com/Widen/dam-drydock-plugin/blob/main/docs/maven-central.md). Set it up once:

```sh
drydock profiles enable maven-central
drydock update
```

Release a version with `mise run release`. It asks for the release version and the next snapshot version, shows what it
will do, and waits for a yes before it changes anything. Pass both versions to skip the version prompts:

```sh
mise run release 1.1.0 1.1.1-SNAPSHOT
```

A release version is `MAJOR.MINOR.PATCH`, optionally followed by a pre-release suffix of `-alpha`, `-beta`, or `-rc`
with an optional number, such as `1.1.0-rc.1`. The release version defaults to the `-SNAPSHOT` version on
`origin/master` with the suffix removed. The next version defaults to the next patch snapshot, such as `1.1.1-SNAPSHOT`
after `1.1.0`. After a pre-release, it defaults to the snapshot of the base version, such as `1.1.0-SNAPSHOT` after
`1.1.0-rc.1`.

The task refuses uncommitted changes, checks out `origin/master`, and runs the other `release:` tasks, which
`mise tasks` lists, in order:

1. `release:version` sets the release version, and the task commits the change and pushes it to `master`.
2. `release:tag` tags `origin/master` with the version and a `v` prefix, such as `v1.1.0`, and pushes the tag. Releases
   up to `1.0.0` have tags without the prefix. It refuses a `-SNAPSHOT` version or a tag that `origin` already has.
3. `release:version` sets the next snapshot version, and the task commits it and pushes it to `master`, so nothing
   pushed later joins the release.
4. `release:publish` checks out the tag, runs `./gradlew check`, and uploads the four libraries as one deployment with
   `maven-central-publish`, which runs `./gradlew publishToMavenCentral` with the four properties set. Without the
   drydock profile, set the properties yourself, such as with `ORG_GRADLE_PROJECT_` environment variables; the task then
   runs `./gradlew publishToMavenCentral` directly.

The task then checks out your branch again. It pushes to `master` without a pull request, so only a member of a team
that may bypass the branch's pull request rule can release. When a step fails, fix the cause and run the remaining
`release:` tasks yourself.

Finally, open [Deployments](https://central.sonatype.com/publishing/deployments) on the Central Portal. When the
deployment shows `VALIDATED`, select **Publish**. Central makes the artifacts available 10 to 30 minutes later. If
validation fails, the deployment lists its errors. Select **Drop**, merge a fix, move the tag to the fixed commit with
`git tag -f` and `git push --force origin v1.1.0`, and run `mise run release:publish 1.1.0`. Central has published
nothing yet, so the version is still free.
