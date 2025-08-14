package tests;

import io.restassured.RestAssured;
import base.BaseTest;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CurrentWeatherTests extends BaseTest {

    @Test(priority = 1, description = "Verify current weather data for valid city")
    public void testGetCurrentWeather() {
        // This method will contain the logic to test the retrieval of current weather data
        // For example, it could call a weather API and assert that the response is as expected
        System.out.println("Testing current weather data retrieval...");

        Response response= RestAssured.given()
                .queryParam("q", "London")
                .queryParam("appid", getApiKey())
                .when()
                .get("/weather");

        response.then()
                .statusCode(200)
                .body("name", equalTo("London"))
                .body("weather[0].main", notNullValue())
                .body("main.temp", notNullValue());

        System.out.println("Current weather data for London retrieved: ");
        System.out.println(response.prettyPrint());

    }

    @Test(priority = 2, description = "Verify current weather data using coordinates")
    public void testGetCurrentWeatherByCoordinates() {
        // This method will contain the logic to test the retrieval of current weather data by coordinates
        System.out.println("Testing current weather data retrieval by coordinates...");

        Response response = RestAssured.given()
                .queryParam("lat", "51.5074")
                .queryParam("lon", "-0.1257")
                .queryParam("appid", getApiKey())
                .when()
                .get("/weather");

        response.then()
                .statusCode(200)
                .body("coord.lat", equalTo(51.5074F))
                .body("coord.lon", equalTo(-0.1278F))
                .body("weather[0].main", notNullValue())
                .body("main.temp", notNullValue());

        System.out.println("Current weather data for coordinates (51.5074, -0.1278) retrieved: ");
        System.out.println(response.prettyPrint());
    }

    @Test(priority = 3, description = "Verify current weather data for invalid API key")
    public void testGetCurrentWeatherInvalidApiKey() {
        // This method will contain the logic to test the retrieval of current weather data with an invalid API key
        System.out.println("Testing current weather data retrieval with invalid API key...");

        Response response = RestAssured.given()
                .queryParam("q", "London")
                .queryParam("appid", "123456789abcdefg") // Invalid API key
                .when()
                .get("/weather");

        response.then()
                .statusCode(401)
                .body("cod", equalTo(401))
                .body("message", equalTo("Invalid API key. Please see https://openweathermap.org/faq#error401 for more info."));

        System.out.println("Invalid API key test passed: ");
        System.out.println(response.prettyPrint());
    }


}
