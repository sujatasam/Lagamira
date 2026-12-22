package day6;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RA_POJO.Reqres_POJO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Faker_ddt {
	 @DataProvider(name = "userData")
	    public Object[][] getUserData() throws IOException {
	        return ExcelUtilityddt.readExcel("Users");
	    }

	    @Test(dataProvider = "userData")
	    public void createUser(String name, String job) {
	        Reqres_POJO user = new Reqres_POJO(name, job);

	        RestAssured
	            .given()
	                .baseUri("https://reqres.in")
	                .basePath("/api/users")
	                .contentType(ContentType.JSON)
	                .body(user)
	            .when()
	                .post()
	            .then()
	                .statusCode(201)
	                .log().all();
	    }
}
