package day1;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
public class CRUD1 {
@Test
public void test() {
	RestAssured
	//pre-condition
	.given()
	.body("{\r\n"
			+ "  \"id\": 0,\r\n"
			+ "  \"category\": {\r\n"
			+ "    \"id\": 0,\r\n"
			+ "    \"name\": \"Dog\"\r\n"
			+ "  },\r\n"
			+ "  \"name\": \"Jack\",\r\n"
			+ "  \"photoUrls\": [\r\n"
			+ "    \"abc\"\r\n"
			+ "  ],\r\n"
			+ "  \"tags\": [\r\n"
			+ "    {\r\n"
			+ "      \"id\": 0,\r\n"
			+ "      \"name\": \"string\"\r\n"
			+ "    }\r\n"
			+ "  ],\r\n"
			+ "  \"status\": \"abc\"\r\n"
			+ "}").contentType(ContentType.JSON)
	
	//http methods
	.when().post("https://petstore.swagger.io/v2/pet")
	
	//response
	.then().assertThat().statusCode(201).log().all();
}
}
