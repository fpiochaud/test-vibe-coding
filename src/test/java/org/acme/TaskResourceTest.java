package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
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

    @Test
    public void testCreateTask() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"title\":\"Test Task\",\"description\":\"Test Description\",\"completed\":false}")
            .when().post("/api/tasks")
            .then()
            .statusCode(201)
            .body("title", is("Test Task"))
            .body("completed", is(false))
            .body("id", notNullValue());
    }

    @Test
    public void testCreateTaskWithBlankTitleFails() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"title\":\"\",\"description\":\"desc\",\"completed\":false}")
            .when().post("/api/tasks")
            .then()
            .statusCode(400);
    }

    @Test
    public void testGetNonExistentTaskReturns404() {
        given()
            .when().get("/api/tasks/999999")
            .then()
            .statusCode(404);
    }
}
