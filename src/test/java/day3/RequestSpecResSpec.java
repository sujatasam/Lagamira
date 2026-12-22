package day3;

import static io.restassured.RestAssured.given;
//import org.junit.BeforeClass;
import org.testng.annotations.Test;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeClass;

public class RequestSpecResSpec  {
	
	RequestSpecification httpReq ;
	ResponseSpecification httpResp;
	
	@BeforeClass
	
	public void setup() {
	 RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
    reqBuilder.setBaseUri("https://reqres.in");
    reqBuilder.setBasePath("/api/users");
    
    httpReq = reqBuilder.build();
    
    ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
    resBuilder.expectStatusCode(200);
   // resBuilder.expectContentType("")
    
    httpResp = resBuilder.build();
 
	}
	@Test
	
	public void getUser() {
	     
	     setup();
	given().spec(httpReq)
	.queryParam("page", 2)

		.param("page", 2).param("id", 8).header("x-api-key", "reqres-free-v1")
		.when().get()
		.then().spec(httpResp).log().all();
	}
	
	@Test
	
	public void getNewUser() {
		  setup();
		given().spec(httpReq)
		.queryParam("page", 3)

		.param("id", 8).header("x-api-key", "reqres-free-v1").when()
			.get("https://reqres.in")
			.then().spec(httpResp).log().body();
		}
}

