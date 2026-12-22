package ddt;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
public class DdtPetstore {
@Test(dataProvider = "testData")
public void test(String status) {
	baseURI = "https://petstore.swagger.io/v2";
	given()
	.when().get("/pet/findByStatus?status="+status)
	.then().log().all();
}

@DataProvider(name = "testData")

public Object[][] testingData(){
	Object[][] obj = new Object[][] {
	{"available"},
	{"sold"},
	{"pending"}	
};
 return obj;
}
}

/*
 *  new Object[] {...} ==> creates an array literal
 *  "available", "sold" are elements
 *  }; ==> ends the return statement
 */
