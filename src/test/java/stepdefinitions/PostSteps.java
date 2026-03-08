package stepdefinitions;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.cucumber.java.en.*;
import io.restassured.response.ResponseBody;
import org.testng.Assert;
import static utils.GlobalVariables.*;
import java.util.HashMap;
import java.util.Map;

public class PostSteps {

    public Response response;

    @Given("Send a POST request to post endpoint")
    public void hitPostEndpoint() {
        RestAssured.baseURI = URL;

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("title", postRequestTitle);
        requestBody.put("body", postRequestBody);
        requestBody.put("userId", postRequestUserId);

        // Build and send the request
        response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post("posts");
    }

    @When("The post endpoint return 201")
    public void postEndpointStatus() {
        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Then("The response body should match the sent data")
    public void assertResponseBody() {
        JsonPath jsonPath = response.jsonPath();

        String title = jsonPath.getString("title");
        String body = jsonPath.getString("body");
        int userId = jsonPath.getInt("userId");

        Assert.assertEquals(title, postRequestTitle);
        Assert.assertEquals(body, postRequestBody);
        Assert.assertEquals(userId, postRequestUserId);
    }
}