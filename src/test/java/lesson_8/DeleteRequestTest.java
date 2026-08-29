package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteRequestTest extends PutRequestTest{

    @Test
    public void testDeleteRequest(){
            String requestBody = "Dog";

            given()
                    .log().all()
                    .contentType("text/plain")
                    .body(requestBody)
                    .when()
                    .delete("/delete")
                    .then()
                    .statusCode(200)
                    .body("data", equalTo(requestBody));
    }
}
