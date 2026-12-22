package day2;

import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
public class Payload_ByJSOnObj {
@Test

public void test() {
	
	
	RestAssured
	
	.given()
	.header("x-api-key", "reqres-free-v1")
	
	.when().get("https://reqres.in/api/unknown/2")
	
	.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("schema1.json"))
	.log().all();
}
}
