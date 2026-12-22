package ddt;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Petstore_ddt2 {
	@Test(dataProvider = "testData")
	public void test(String status) {
		baseURI = "https://petstore.swagger.io/v2";
		given()
		.when().get("/pet/findByStatus?status="+status)
		.then().log().all();
	}

	@DataProvider(name = "testData")

	public Object[][] testingData(){
		Object[][] obj = new Object[][] {
		{"available"},
		{"sold"},
		{"pending"}	
	};
	 return obj;
	}
	}

