package ninzahrm;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

import org.testng.annotations.Test;

import java.util.Random;

import static io.restassured.RestAssured.*;

public class CRUDTest {

    String projectName;

    @Test(priority = 1)
    public void createProject() {

        RestAssured.baseURI = "http://49.249.28.218:8091";

        Random random = new Random();
        int num = random.nextInt(2000);

        projectName = "Loki_" + num;

        PojoNinza obj = new PojoNinza();
        obj.setCreatedBy("Lokesh");
        obj.setProjectName(projectName);
        obj.setStatus("Created");
        obj.setTeamSize(0);

        Response res = given()
                .contentType(ContentType.JSON)
                .body(obj)
        .when()
                .post("/addProject");

        res.then().assertThat()
                .statusCode(201)
                .log().all();
    }

    @Test(priority = 2)
    public void getProject() {

        given()
            .pathParam("pname", projectName)
        .when()
            .get("/projects/{pname}")
        .then()
            .assertThat()
            .statusCode(200)
            .log().all();
    }

    @Test(priority = 3)
    public void updateProject() {

        PojoNinza obj = new PojoNinza();
        obj.setCreatedBy("Lokesh");
        obj.setProjectName(projectName);
        obj.setStatus("On Going");
        obj.setTeamSize(5);

        given()
            .contentType(ContentType.JSON)
            .pathParam("pname", projectName)
            .body(obj)
        .when()
            .put("/projects/{pname}")
        .then()
            .assertThat()
            .statusCode(200)
            .log().all();
    }

    @Test(priority = 4)
    public void deleteProject() {

        given()
            .pathParam("pname", projectName)
        .when()
            .delete("/projects/{pname}")
        .then()
            .assertThat()
            .statusCode(204)
            .log().all();
    }
}