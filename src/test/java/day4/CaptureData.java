package day4;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CaptureData {
	
	long Id;
@Test(priority =1)
public void addPet() {
	baseURI = "https://petstore.swagger.io/v2";
	Response resp = given().body("{\r\n"
			+ "  \"id\": 0,\r\n"
			+ "  \"category\": {\r\n"
			+ "    \"id\": 0,\r\n"
			+ "    \"name\": \"Dog\"\r\n"
			+ "  },\r\n"
			+ "  \"name\": \"Sheeru\",\r\n"
			+ "  \"photoUrls\": [\r\n"
			+ "    \"string\"\r\n"
			+ "  ],\r\n"
			+ "  \"tags\": [\r\n"
			+ "    {\r\n"
			+ "      \"id\": 0,\r\n"
			+ "      \"name\": \"string\"\r\n"
			+ "    }\r\n"
			+ "  ],\r\n"
			+ "  \"status\": \"available\"\r\n"
			+ "}").contentType(ContentType.JSON)
	
	.when().post("/pet");
	
	resp.then().assertThat().statusCode(200).log().all();
	
	String petName = resp.jsonPath().getString("name");
	System.out.println(petName);
	
	String Name = resp.jsonPath().getString("category.name");
	System.out.println("Name of Pet: "+Name);
	
	 Id = resp.jsonPath().getLong("id");
	System.out.println("Id: "+ Id);
}
@Test(dependsOnMethods = "addPet")

public void getPet() {
	given().pathParam("petId", Id)
	
	.when().get("https://petstore.swagger.io/v2/pet/{petId}")
	.then().assertThat().statusCode(200);
}

@Test(dependsOnMethods = "getPet")
public void deletePet() {
	given().pathParam("petId", Id)
	
	.when().delete("https://petstore.swagger.io/v2/pet/{petId}")
	.then().assertThat().statusCode(200);
}

}
