package day5;

import java.util.logging.Filter;
import java.util.logging.LogRecord;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class CustomLogging implements Filter{
@Test

public void test(){
	Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {

        System.out.println("➡ Request URI: " + requestSpec.getURI());
        System.out.println("➡ Method: " + requestSpec.getMethod());
        System.out.println("➡ Headers: " + requestSpec.getHeaders());
        System.out.println("➡ Body: " + requestSpec.getBody());

        Response response = ctx.next(requestSpec, responseSpec);

        System.out.println("⬅ Status Code: " + response.getStatusCode());
        System.out.println("⬅ Response Body: " + response.getBody().asPrettyString());

        return response;
}}

@Override
public boolean isLoggable(LogRecord record) {
	// TODO Auto-generated method stub
	return false;
}}
	
	class TestWithFilter {

	    public void main(String[] args) {
	        given()
	            .filter(new CustomLog())  //  Attach the custom filter
	            .baseUri("https://reqres.in/api")
	            .body("{\"name\":\"morpheus\",\"job\":\"leader\"}")
	            .header("Content-Type", "application/json")
	        .when()
	            .post("/users")
	        .then()
	            .statusCode(201);
	    }
}
