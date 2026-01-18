package om.ollama.java;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
class AIServiceAPIsTest {

    @Test
    void testPoetServiceAPI() {
       /*given()
          .when().get("/ai-services/poet?lines=3&topic=health")
          .then()
             .statusCode(200)
             .body();*/
    }

    @Test
    void testPoetEndpoint() {
       /* given()
          .when().get("/hello")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus REST"));*/
    }

}