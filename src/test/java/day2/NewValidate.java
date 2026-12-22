package day2;

import org.hamcrest.Matchers;
//import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;

import java.io.File;

public class NewValidate {
@Test

public void test() {
	File file = new File("./src/test/resources/petstore.json");
	
	Response res = given().body(file)
	.contentType(ContentType.JSON)
	.when().post("https://petstore.swagger.io/v2/pet");
	
	res.then().body("name", equalTo("Bruno"))
	.body("status", equalTo("Unavailable"))
	.body("tag[0].name", equalTo("string"))
	.body("abc", Matchers.equalTo("abc"));
}
}
