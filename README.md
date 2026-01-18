# ollama-java

* Repository to test the calling of Ollama local models, tooling and summarization.
* I created this to learn the capalibities and test the invocations from Java.
* Used Quarkus Lang4J and Ollama extension for the same.
* After this integration, realized that, integrating with LLMs is easy and anyone can do it.

As of now, exposed 3 APIs:  

1. `/ai-services/poet` - Using llama models to return poetry.  
2. `/ai-services/cooridnates` - Using llama model tooling capabilties to call the external API and fetch city Longitude and Latitude coodinates. To use this, you need API key from: "https://geocode.maps.co/"  
3. `/ai-services/summarize` - Send a paragraph to the API and summarize it nicely.  
4. Visit: https://ziti4mt8z2.apidog.io  to view the APIs. If you run the project locally, you can use APIDog APIs to connect and test.  


Configuring the project:  

1. I used Quarkus and Java 25 to setup and run the project. I suppost it should work with Java 21 too.
2. Goto the code and find: `application.properties`. Update the values, for details see below.
3. Run command: "./gradlew build" to build the project.
4. Run command: "./gradlew quarkusDev" to start the project.
5. Make sure your local ollama app is installed and running.

------  

**application.properties** structure:  
```properties
# Add your https://geocode.maps.co/, it's free you can use it.
geocode_maps_api_key=XXXX
# Chat model. 
quarkus.langchain4j.ollama.chat-model.model-name=llama3.1

#quarkus.langchain4j.ollama.chat-model.temperature=0
quarkus.langchain4j.timeout=60s
quarkus.langchain4j.chat-model.provider=ollama
# Embedding model
quarkus.langchain4j.ollama.embedding-model.model-name=snowflake-arctic-embed:latest
```

Codebase:  
1. `src/main/java/om/ollama/java/AIServiceAPIs.java` - All the 3 APIs are present in this file.
2. `src/main/java/om/ollama/java/PoetService.java` - PoetService
3. `src/main/java/om/ollama/java/CoordinatesFetcher.java` - Responsible for fetching Coordinates from geocode.maps.co
4. `src/main/java/om/ollama/java/WeatherService.java` - WeatherService only added for fetching coordinates. Later on will add weather tool.
5. `src/main/java/om/ollama/java/SummarizationService.java` - Summarization Service.

------  

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./gradlew quarkusDev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./gradlew build
```

It produces the `quarkus-run.jar` file in the `build/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `build/quarkus-app/lib/` directory.

The application is now runnable using `java -jar build/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./gradlew build -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar build/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./gradlew build -Dquarkus.native.enabled=true
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./gradlew build -Dquarkus.native.enabled=true -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./build/om.ollama-java-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/gradle-tooling>.

## Provided Code

### REST

Easily start your REST Web Services

[Related guide section...](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)


# Ollama + Java

1. ./gradlew addExtension --extensions="io.quarkiverse.langchain4j:quarkus-langchain4j-ollama"
