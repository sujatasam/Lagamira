package seri_Deseri;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ra_POJO.Reqres_POJO;

import static io.restassured.RestAssured.*;

public class Ser_New {
	Response resp;
@Test

public void test() {
	Reqres_POJO user = new Reqres_POJO("Sujata", "QA Engineer");

	  resp = given().header("x-api-key", "reqres-free-v1")
	  
	    .contentType(ContentType.JSON)
	    .body(user)  
	.when()
	    .post("https://reqres.in/api/users");
	//resp.then().statusCode(201);


Reqres_POJO createdUser = resp.as(Reqres_POJO.class);  
 System.out.println(createdUser.getName());
 System.out.println(createdUser.getJob());
}
}
