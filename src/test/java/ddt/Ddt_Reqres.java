package ddt;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Ddt_Reqres {
@Test(dataProvider = "testData")

public void test(String name, String job) {
	
	RA_POJO.Reqres_POJO req = new RA_POJO.Reqres_POJO(name, job);
	RestAssured
	.given().header("x-api-key","reqres_319b394746f24657b9c74d3d5814c964")
	.body(req).contentType(ContentType.JSON)
	.when().post("https://reqres.in/api/users")
	.then().log().body().statusCode(201);
}

@DataProvider(name="testData")
public Object[][] testingData(){
	Object[][] obj = new Object[][] {
		
	{"morpheus", "leader"},
	{"smita", "hr"},
	{"ashritha", "TE"}	
};
 return obj;
}
}
/*
 *  @DataProvider - to supply test data.
 *  In TestNG, when we use a @DataProvider, the test method 
 *  must have parameters that match the data provider
 *  String name, String job --> to receive values from each row
 * 
 */

