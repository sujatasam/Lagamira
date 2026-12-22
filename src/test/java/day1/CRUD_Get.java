package day1;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CRUD_Get {
@Test

public void getTest() {
	RestAssured
	.given()
	.when().get("https://petstore.swagger.io/v2/pet/9223372036854775807")
	.then().assertThat().statusCode(200);
}
}
