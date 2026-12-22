package day6;

import org.testng.annotations.Test;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class UploadDownloadFile {
	String fileURL = "https://api.escuelajs.co/api/v1/files/27bf.txt";
@Test

public void test() throws IOException {
	
	File file = new File("./src/test/resources/newFileupload.txt");
	Response resp = given().multiPart("file", file )
	//.when().post("https://api.escuelajs.co/api/v1/files/upload");
			.when().get("https://api.escuelajs.co/api/v1/files/upload");
	resp.then().log().all().statusCode(200);
	
	if (resp.getStatusCode() == 200) {
		 FileOutputStream fos = new FileOutputStream(fileURL);
			fos.write(resp.asByteArray());
			fos.close();
		System.out.println("downloaded");
	} 
		else {
		System.out.println("not downloaded");

	}
}

@Test

public void uploadPhoto() {
	File file1 = new File("./src/test/resources/puppy.png");
	given().multiPart("file", file1)
	.multiPart("additionalMetadata", "cute pet photo")
	.when().post("https://petstore.swagger.io/v2/pet/9223372036854741904/uploadImage")
	.then().log().all().statusCode(200);
}
}
//https://api.escuelajs.co/api/v1/files/upload