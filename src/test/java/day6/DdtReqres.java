package day6;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
public class DdtReqres {
    @Test(dataProvider = "userIds")
    public void testUserEndpoint(int userId) {
        RestAssured.baseURI = "https://reqres.in/api";

        Response response = RestAssured
                .given().header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users/" + userId)
                .then()
                .statusCode(200)
                .extract().response();

        int actualId = response.jsonPath().getInt("data.id");
        Assert.assertEquals(actualId, userId, "User ID mismatch");
    }
	@DataProvider(name = "userIds")
    public Object[][] provideUserIds() {
        return new Object[][]{
                {1}, {2}, {3}, {4}
        };
    }

}

