# Contributing

## Local build

Use Maven 3.9.x and a JDK from the CI matrix (11, 17, 21, 25 or 27).
Check the active JDK with `mvn -version`. The build targets Java 11.

```shell
mvn clean verify jacoco:report
```

This runs the Kotlin and Java tests and builds the library, sources and Dokka
Javadoc JARs. The coverage report is in `target/site/jacoco/index.html`.

The Kotlin compiler plugin and standard library versions are deliberately
separate. Kotlin 2.0 language mode keeps this library consumable from Kotlin
1.9.22. Check both the older and current Kotlin consumers when upgrading.
See the [Maven example](examples/maven-simple/README.md).

## Pull requests

Fork the repository, create a branch, add tests for your change, and open a
pull request against `master`. After merging, you can ask the contributors
bot for credit by commenting on the PR.

> @all-contributors please add @your-username for code and test!

## Maintainer release checks

Use JDK 25 for the release profile. Update the project version, README,
example dependency and `CHANGE_HISTORY.md` together. Verify the JDK with
`mvn -version` and use a clean checkout of the reviewed commit.

```shell
# Sign the artifacts locally with GPG.
mvn -DperformRelease=true clean verify

# Assemble a local bundle using the signed files, without invoking deploy.
set -e
version=6.6.0
name=dotenv-kotlin-$version
dest=target/staging/io/github/cdimascio/dotenv-kotlin/$version
mkdir -p "$dest"
cp pom.xml "$dest/$name.pom"
cp target/"$name"*.jar target/"$name"*.asc "$dest/"
(
  cd "$dest"
  for file in *.pom *.jar; do
    gpg --verify "$file.asc" "$file"
    for bits in 1 256 512; do
      shasum -a "$bits" "$file" | awk '{print $1}' > "$file.sha$bits"
    done
    openssl dgst -md5 "$file" | awk '{print $NF}' > "$file.md5"
  done
)
(cd target/staging && zip -qr ../central-bundle.zip io)
unzip -t target/central-bundle.zip
```

Check `target/central-bundle.zip` for the POM, library, sources and Javadoc,
their detached signatures and checksums. Run the packaged consumer on Java 11.

## Publication

After approval, use the [Central Portal](https://central.sonatype.com/publishing)
to upload the reviewed bundle for validation and manually publish it. The
Maven plugin also supports an explicit upload with
`-Dcentral.skipUpload=false` during a release deploy. That path needs a
Central Portal user token under server ID `ossrh` in Maven settings and creates
a new bundle. Automatic publication is disabled. Keep credentials outside Git.

After confirming the version on Maven Central, tag the release commit and
attach the same four artifacts and detached signatures to the GitHub release.
