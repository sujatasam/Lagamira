package day6;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Petddt {
@Test(dataProvider = "TestData")

public void test(String status) {
	RestAssured.given()
	.when().get("https://petstore.swagger.io/v2/pet/findByStatus?status="+status)
	.then().log().all().statusCode(200);
}

 @DataProvider(name = "TestData")
 public String[] test2(){
	 String[] obj = new String[] {	 
		 "available, sold",
		 
	 };
	 return obj;
 }
}
