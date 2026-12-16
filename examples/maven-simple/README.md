# Maven example

From the repository root, use Maven 3.9.x and JDK 25 to install the candidate
in your local Maven repository and build a standalone Kotlin consumer.

```shell
mvn clean install
cd examples/maven-simple
mvn clean package
java -jar target/dotenv-kotlin-example-1.0-SNAPSHOT-jar-with-dependencies.jar
```

The example reads `src/resources/.env` relative to the example directory.
With `MY_ENV` and `MY_ENV2` unset in the host environment, it prints

```text
MY_ENV: MY_VALUE
MY_ENV2: Default Value
```

To test the older compiler, switch to JDK 11 and run
`mvn -Dkotlin.version=1.9.22 clean package` in this directory. Both example
JARs run on Java 11.
