package day3;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Parameters {
@Test

public void getUser() {
	RestAssured.given()
	
	.when().get("https://reqres.in/api/users?page=2")
	
	.then().assertThat().statusCode(200);
}

@Test
public void getNewUser() {
RestAssured.given().pathParam("RP1", "api")
.pathParam("RP2", "users")

.when().get("https://reqres.in/{RP1}/{RP2}?page=2")

.then().assertThat().statusCode(200);
}

@Test
public void getQuery() {
RestAssured.given().pathParam("RP1", "api")
.pathParam("RP2", "users").queryParam("page", 2)
.queryParam("id", 7)
.header("x-api-key", "reqres-free-v1")

.when().get("https://reqres.in/{RP1}/{RP2}")

.then().assertThat().statusCode(200).log().all();
}

@Test
public void getParam() {
RestAssured.given().pathParam("RP1", "api")
.pathParam("RP2", "users")
//.queryParam("page", 2).queryParam("id", 7)

.param("page", 2).param("id", 8)
.header("x-api-key", "reqres-free-v1")

.when().get("https://reqres.in/{RP1}/{RP2}")

.then().assertThat().statusCode(200).log().all();
}

}
