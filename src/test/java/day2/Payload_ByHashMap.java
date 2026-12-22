package day2;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Payload_ByHashMap {
@Test

public void test() {
	HashMap< String, String> hsp = new HashMap<String, String>();
	hsp.put("name", "Tanuja");
	hsp.put("job", "Trainer");
	RestAssured
	
	.given().body(hsp).contentType(ContentType.JSON).header("x-api-key", "reqres-free-v1")
	
	.when().post("https://reqres.in/api/users")
	
	.then().log().all();
}
}
