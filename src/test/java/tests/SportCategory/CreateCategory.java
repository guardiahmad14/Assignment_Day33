package tests.SportCategory;

import body.sportCategory.CreateSportCategory;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;
import utils.Utils;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import static io.restassured.RestAssured.given;

public class CreateCategory {

    private String token;

    @BeforeClass
    public void setup() throws Exception {
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl"); // untuk memanggil baseURL

        FileReader reader = new FileReader("src/resources/json/token.json");
        JSONObject tokenJson = new JSONObject(new org.json.JSONTokener(reader));
        token = tokenJson.getString("token");
        reader.close();
    }

    @Test
    public void CreateCategory() throws IOException { //membuat body dari class
        CreateSportCategory bodyObj = new CreateSportCategory();
        JSONObject requestBody = bodyObj.getBodyCreateSportCategory(Utils.generateRandomTitle());

        //mengirim reques post
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/sport-categories/create")
                .then()
                .extract().response();

        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200);

        // Validasi error = false
        Assert.assertFalse(response.jsonPath().getBoolean("error"));

        // Validasi message
        Assert.assertEquals(response.jsonPath().getString("message"), "data saved");

        // Save category id
        String category_id = response.jsonPath().getString("result.id");
        System.out.println("Category ID: " + category_id);

        JSONObject tokenJson = new JSONObject();
        tokenJson.put("category_id", category_id);

        try (FileWriter file = new FileWriter("src/resources/json/category_id.json")) {
            file.write(tokenJson.toString(4)); // 4 = indentation
            file.flush();

        }
    }
    @Test
    public void CreateCategoryInvalidName()throws IOException { //body dari class
    CreateSportCategory bodyObj = new CreateSportCategory();
    JSONObject requestBody = bodyObj.getBodyCreateSportCategory("");

    //kirim request
        Response response = given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/sport-categories/create")
                .then()
                .extract().response();
        System.out.println("Response: " + response.asString());

        // Validasi status code
        Assert.assertEquals(response.getStatusCode(), 406);

        // Validasi message
        Assert.assertEquals(response.jsonPath().getString("message"), "The name field is required.");
    }
}
