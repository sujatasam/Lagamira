package ddt;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;

public class DDTByExcelReqres {
	@Test(dataProvider = "data")
	public void test(String name, String job) {
		String req = "{\"name\": \"" + name +"\",\"job\": \"" + job +"\"}";
	
	given().header("x-api-key","reqres-free-v1")
	.body(req).contentType(ContentType.JSON)
	.when().post("https://reqres.in/api/users")
	.then().log().body().statusCode(201);
}
	@DataProvider(name="data")
	public Object[][] getExcelData() throws Exception{
		String path = "./src/test/resources/DDT2reqres.xlsx";
		return ExcelUtility.readExcel(path, "sheet1");
		
	}
}

