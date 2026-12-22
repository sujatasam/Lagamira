package day6;

import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.matchesXsdInClasspath;
import java.io.File;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class XMLValidation {
	@Test
	public void test() {
	File file = new File("./src/test/resources/petstore.json");
	
	Response res = given().body(file)
			.header("Accept", "application/xml")
	.contentType(ContentType.JSON)
	.when().post("https://petstore.swagger.io/v2/pet");
	
	res.then().assertThat().statusCode(200).log().all()
	.body(matchesXsdInClasspath("NewPet.xsd"));
}
}