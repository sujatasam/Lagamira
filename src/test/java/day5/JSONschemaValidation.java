package day5;

import static org.junit.Assert.assertThat;

//import static org.junit.Assert.assertThat;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.ValidatableResponse;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static io.restassured.RestAssured.*;

public class JSONschemaValidation {
@Test

public void test() {
	ValidatableResponse response = (ValidatableResponse)given()
	
	.when().get("https://gorest.co.in/public/v2/users")
	
	.then().assertThat().statusCode(200);
    //.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("newGoRest.json"));
	
	assertThat(response.extract().body().asString(), matchesJsonSchemaInClasspath("gorest_info.json"));
	
}
}
