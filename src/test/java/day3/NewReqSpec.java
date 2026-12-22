package day3;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class NewReqSpec {
	
	RequestSpecification httpReq;
	ResponseSpecification httpResp;
	@BeforeClass
	public void setUp() {
		RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
		reqBuilder.setBaseUri("https://reqres.in");
		reqBuilder.setBasePath("/api/users");
		
		ResponseSpecBuilder respBuilder = new ResponseSpecBuilder();
		respBuilder.expectStatusCode(200);
		respBuilder.expectHeader("Content-Type", "application/json; charset=utf-8");
		
		httpReq = reqBuilder.build();
		httpResp = respBuilder.build();
		
	}
	
	@Test
	
	public void getUser() {
		//setUp();
		RestAssured.given().spec(httpReq)
		.pathParam("RP", "2")
		.header("x-api-key" , "reqres-free-v1")
		.when().get("{RP}")
		
		.then().spec(httpResp);
		
	}
	
	@Test
	public void getUserUnknown() {
		setUp();
		RestAssured.given().spec(httpReq).queryParam("page", 2)
		//.pathParam("RP", "23")
		.header("x-api-key" , "reqres-free-v1")
		.when().get()
		
		.then().spec(httpResp);
		
	}
	

}
