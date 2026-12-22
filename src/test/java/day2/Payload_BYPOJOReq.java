package day2;

import org.testng.annotations.Test;

import RA_POJO.Reqres_POJO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Payload_BYPOJOReq {
@Test

public void test() {
	
	//Reqres_POJO req = new Reqres_POJO("Sam", "TE");
	Reqres_POJO req1 = new Reqres_POJO();
	req1.setName("Sam");
	req1.setJob("TE");
	
	
	RestAssured
	
	.given().body(req1).contentType(ContentType.JSON)
	.header("x-api-key", "reqres-free-v1")
	
	.when().post("https://reqres.in/api/users")
	
	.then().assertThat().statusCode(201).log().all();
}
}
