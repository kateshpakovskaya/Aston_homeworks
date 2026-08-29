package lesson_8;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PutRequestTest extends PostmanEchoTest {

    @Test
    public void testPutRequest() {
        String requestBody = "20.02.1995";
        given()
                .log().body()
                .contentType("text/plain")
                .body(requestBody)
                .when()
                .put("/put")
                .then()
                .log().body()
                .statusCode(200)
                .body("data", equalTo(requestBody));
    }
}
