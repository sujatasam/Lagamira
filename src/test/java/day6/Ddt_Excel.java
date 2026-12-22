package day6;
import static io.restassured.RestAssured.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
public class Ddt_Excel {               
	@DataProvider(name = "excelData")
    public Object[][] getExcelData() throws Exception {
        String path = "src/test/resources/ReqresDDT.xlsx";
        return ExcelUtilityddt.readExcel(path, "sheet1");
    }
    @Test(dataProvider = "excelData")
    public void postUserUsingExcel(String name, String job) {
        baseURI = "https://reqres.in";
        String payload = "{ \"name\": \"" + name + "\", \"job\": \"" + job + "\" }";
            given().header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(payload)
            .when()
                .post("/api/users")
            .then()
                .statusCode(201)
                .log().body();
    }
}


