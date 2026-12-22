package day2;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Payload_ByJSONFile {
@Test

public void test() {
	
	File file = new File("./src/test/resources/petstore.json");
	RestAssured
	
	.given().body(file)
	.contentType(ContentType.JSON)
	.when().post("https://petstore.swagger.io/v2/pet")
	
	.then().assertThat().statusCode(200).log().all();
}
}
