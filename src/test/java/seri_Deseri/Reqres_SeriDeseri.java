package seri_Deseri;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import ra_POJO.Reqres_POJO;
import static io.restassured.RestAssured.*;
public class Reqres_SeriDeseri {
@Test
public void test() {
	
	//Serialization
	Reqres_POJO req = new Reqres_POJO("Sameer", "Test Lead");
	Response response = given().contentType(ContentType.JSON).body(req)
	.header("x-api-key", "reqres-free-v1")
	.when().post("https://reqres.in/api/users");

	//Deserialization
	
	 Reqres_POJO des = response.as(Reqres_POJO.class);
	 System.out.println(des.getName());
	 System.out.println(des.getJob());
	
/*response.as() ==>method from the response interface that is used to convert 
 * json(responseBody) to java. It helps in easily accessing fields from response 
 * without manually parsing (ObjectMapper)
 * 
 * @JsonIgnoreProperties(ignoreUnknown = true) ==> this Annotation is in POJO class 
 * used to ignore extra or unknown fields in the JSON response that is not defined 
 * in Java class
 */
}
}
