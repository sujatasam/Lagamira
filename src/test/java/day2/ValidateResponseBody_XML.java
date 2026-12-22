package day2;

import java.io.File;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.matchesXsdInClasspath;
public class ValidateResponseBody_XML {
@Test

public void test() {
		
		File file = new File("./src/test/resources/petstore.json");
		
		
		Response res = given().body(file)
				.header("Accept", "application/xml")
		.contentType(ContentType.JSON)
		.when().post("https://petstore.swagger.io/v2/pet");
		
		res.then().assertThat().statusCode(200).log().all()
	
		.body("name", equalTo("Bruno"))
	.body("name", instanceOf(String.class))
		.body(matchesXsdInClasspath("NewPet.xsd"));
		//.body("id", notNullValue())
		//.body("name", startsWith("B"))
		//.body("status", equalToIgnoringCase("Unavailable"));;
	//	.log().all();
 
		
}



	
}


//Content-Type: application/json
//Transfer-Encoding: chunked