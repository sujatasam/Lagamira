package day2;

import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import RA_POJO.Category_POJO;
import RA_POJO.Petstore_POJO;
import RA_POJO.Tag_POJO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Payload_ByPOJOPet {
@Test

public void test() {
	
	Category_POJO cat = new Category_POJO();
	cat.setName("Dog");
	cat.setId(1);
	
	
	Tag_POJO tagpojo = new Tag_POJO();
	tagpojo.setId(10);
	tagpojo.setName("ABC");
	
	Petstore_POJO pet = new Petstore_POJO();
	pet.setId(0);
	pet.setName("Bruno");
	pet.setStatus("Sold");
	
	List<String> url =Arrays.asList("https://www.google.com");
	pet.setPhotoUrls(url);
	
	pet.setCategory(cat);
	
	List<Tag_POJO> tag1 = new ArrayList<Tag_POJO>();
	tag1.add(tagpojo);
	pet.setTags(tag1);
	
	
	Response res = RestAssured
	.given().contentType(ContentType.JSON).body(pet)
	.when().post("https://petstore.swagger.io/v2/pet");
	res.then().assertThat().log().all().statusCode(200)
	.body("photoUrls", equalTo("https://www.google.com"));
}
}
