package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class TaskResourceTest {

    @Test
    public void testGetAllTasks() {
        given()
            .when().get("/api/tasks")
            .then()
            .statusCode(200)
            .body(notNullValue());
    }
}
