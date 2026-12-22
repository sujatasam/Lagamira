package day6;

import org.testng.annotations.Test;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.RestAssured;

@Epic("Epic-01")
@Feature("get Pet")
public class AllureReportGen {
	@Test

	public void getTest() {
		RestAssured
		.given()
		.when().get("https://petstore.swagger.io/v2/pet/9223372036854775807")
		.then().assertThat().statusCode(200);
	}
}
