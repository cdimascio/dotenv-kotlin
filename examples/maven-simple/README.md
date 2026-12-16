# dotenv-kotlin with Maven

This example uses dotenv-kotlin 6.6.0 and dotenv-java 3.3.0 from Maven Central.
Build with Maven 3.9.x and JDK 17 or later for Kotlin 2.5.0. The example
targets Java 11. From the repository root, run

```sh
cd examples/maven-simple
mvn -q compile exec:java
```

With no local `.env` or host overrides, the example prints

```text
MY_ENV: MY_VALUE
MY_ENV2: Default Value
```

[`src/main/resources/.env`](src/main/resources/.env) supplies `MY_ENV`.
The example uses a fallback for `MY_ENV2` because the file omits it.
Maven packages this file in the JAR, so keep real secrets out of it.

To see how host variables take precedence, try this in a POSIX shell.

```sh
MY_ENV=override MY_ENV2=set mvn -q compile exec:java
```

The output changes to `MY_ENV: override` and `MY_ENV2: set`.

## Run the standalone JAR

```sh
mvn clean package
java -jar target/dotenv-kotlin-example-1.0-SNAPSHOT-jar-with-dependencies.jar
```

The JAR includes the sample file and dependencies. It runs on Java 11 even
when built with JDK 25. If your build JDK is 11, use the Kotlin 1.9 compiler
from the compatibility check in CI.

```sh
mvn -Dkotlin.version=1.9.22 clean package
java -jar target/dotenv-kotlin-example-1.0-SNAPSHOT-jar-with-dependencies.jar
```
