package tests;
//
import io.restassured.RestAssured;
import base.BaseTest;
import io.restassured.response.Response;
import junit.framework.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ForecastWeatherTests extends BaseTest {

    @Test(priority=1, description = "Verify  weather forecast for valid city")
    public void testWeatherForecast_validCity(){
        System.out.println("Testing weather forecast for valid city...");

        Response response=RestAssured.given()
                .queryParam("q","London")
                .queryParam("appid", getApiKey())
                .when()
                .get("/forecast");

        response.then().assertThat()
                .statusCode(200)
                .body("city.name",equalTo("London"))
                .body("list", not(empty()));

        System.out.println("Forecast Count: " + response.path("cnt"));
        System.out.println(response.prettyPrint());
    }

    @Test(priority = 2, description = "Verify Weather for Invalid City")
    public void testWeatherForecast_invalidCity()
    {
        System.out.println("Testing Weather Forecast for invalid City...");

        Response response=RestAssured.given()
                .queryParam("q","ThisCityDoesNotExist12345")
                .queryParam("appid",getApiKey())
                .when()
                .get("/forecast");

        response.then()
                .statusCode(404)
                .body("cod",equalTo("404"))
                .body("message",equalTo("city not found"));

        System.out.println("Invalid City Weather Forecase response: ");
        System.out.println(response.prettyPrint());

    }
}
