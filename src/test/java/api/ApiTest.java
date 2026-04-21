package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * ApiTest — REST Assured API tests against reqres.in (free public test API).
 * No browser needed — these run independently from UI tests.
 *
 * Runs in parallel with LoginTest because of testng.xml parallel="tests"
 */
public class ApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }

    // ── GET Tests ─────────────────────────────────────────────────

    @Test(description = "GET /api/users — returns 200 with user list",
          priority = 1)
    public void testGetUserList() {
        given()
            .header("Content-Type", "application/json")
        .when()
            .get("/api/users?page=1")
        .then()
            .statusCode(200)
            .body("data",          not(empty()))
            .body("data[0].id",    notNullValue())
            .body("data[0].email", notNullValue());
    }

    @Test(description = "GET /api/users/2 — returns single user with correct ID",
          priority = 2)
    public void testGetSingleUser() {
        given()
        .when()
            .get("/api/users/2")
        .then()
            .statusCode(200)
            .body("data.id",         equalTo(2))
            .body("data.email",      notNullValue())
            .body("data.first_name", notNullValue());
    }

    @Test(description = "GET /api/users/999 — non-existent user returns 404",
          priority = 3)
    public void testGetNonExistentUser() {
        given()
        .when()
            .get("/api/users/999")
        .then()
            .statusCode(404);
    }

    // ── POST Tests ────────────────────────────────────────────────

    @Test(description = "POST /api/users — creates user and returns 201",
          priority = 4)
    public void testCreateUser() {
        String requestBody = """
            {
              "name": "QA Automation Engineer",
              "job":  "Test Automation"
            }
            """;

        Response response =
            given()
                .header("Content-Type", "application/json")
                .body(requestBody)
            .when()
                .post("/api/users")
            .then()
                .statusCode(201)
                .body("name", equalTo("QA Automation Engineer"))
                .body("job",  equalTo("Test Automation"))
                .body("id",   notNullValue())
                .extract().response();

        String id = response.jsonPath().getString("id");
        Assert.assertNotNull(id, "Created user should have an ID");
        System.out.println("Created user ID: " + id);
    }

    @Test(description = "POST /api/login — valid credentials return token",
          priority = 5)
    public void testLoginReturnsToken() {
        String requestBody = """
            {
              "email":    "eve.holt@reqres.in",
              "password": "cityslicka"
            }
            """;

        Response response =
            given()
                .header("Content-Type", "application/json")
                .body(requestBody)
            .when()
                .post("/api/login")
            .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract().response();

        String token = response.jsonPath().getString("token");
        Assert.assertNotNull(token, "Login response should include a token");
        System.out.println("Auth token: " + token);
    }

    @Test(description = "POST /api/login — missing password returns 400",
          priority = 6)
    public void testLoginMissingPassword() {
        String requestBody = "{ \"email\": \"eve.holt@reqres.in\" }";

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .post("/api/login")
        .then()
            .statusCode(400)
            .body("error", equalTo("Missing password"));
    }

    // ── PUT / DELETE Tests ────────────────────────────────────────

    @Test(description = "PUT /api/users/2 — updates user and returns 200",
          priority = 7)
    public void testUpdateUser() {
        String requestBody = """
            {
              "name": "Updated Name",
              "job":  "Senior QA Engineer"
            }
            """;

        given()
            .header("Content-Type", "application/json")
            .body(requestBody)
        .when()
            .put("/api/users/2")
        .then()
            .statusCode(200)
            .body("name", equalTo("Updated Name"))
            .body("job",  equalTo("Senior QA Engineer"))
            .body("updatedAt", notNullValue());
    }

    @Test(description = "DELETE /api/users/2 — returns 204 No Content",
          priority = 8)
    public void testDeleteUser() {
        given()
        .when()
            .delete("/api/users/2")
        .then()
            .statusCode(204);
    }
}
