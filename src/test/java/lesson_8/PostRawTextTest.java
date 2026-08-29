package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostRawTextTest extends PostmanEchoTest {

    @Test
    public void testPostRawTextRequest() {
        String requestBody = "{\"name\": \"Tom\", \"age\": 18}";

        given()
                .log().body()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .log().body()
                .statusCode(200)
                .body("json.name", equalTo("Tom"))
                .body("json.age", equalTo(18))
                .body("data.name", equalTo("Tom"));
    }
}
