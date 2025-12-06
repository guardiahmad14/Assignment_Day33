package tests.SportCategory;

import body.sportCategory.UpdateSportCategory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

public class UpdateCategory {

    @Test
    public void UpdateCategory() throws Exception {
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        //mengambil token dari token.json
        String tokenFile = "src/resources/json/token.json";
        String tokenContent = new String(Files.readAllBytes(Paths.get(tokenFile)));
        JSONObject tokenJson = new JSONObject(tokenContent);
        String token = tokenJson.getString("token");

        //mengambil activity id dari file activity.json
        String categoryFile = "src/resources/json/category_id.json";
        String categoryContent = new String(Files.readAllBytes(Paths.get(categoryFile)));
        JSONObject activityJson = new JSONObject(categoryContent);
        int categoryId = activityJson.getInt("category_id");

        //Baca body dari file Json
        UpdateSportCategory bodyHelper = new UpdateSportCategory();
        JSONObject requestBody = bodyHelper.UpdateSportCategory("src/resources/json/category_id.json");

        //mengirim request put
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/sport-categories/update/" + categoryId)
                .then()
                .extract().response();

        //Print Response
        System.out.println("Response: " + response.asString());
        System.out.println("Category ID: " + categoryId);

        //Validasi
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "data saved");
    }
}
