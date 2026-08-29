package lesson_8;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetRequestTest extends PostmanEchoTest {

    @Test
    public void testGetRequest() {
        given()
                .log().params()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .log().body()
                .statusCode(200)
                .body("args", equalTo(Map.of("foo1", "bar1", "foo2", "bar2")));
    }
}
