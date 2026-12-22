package day6;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class NewFileDownload {
@Test

public void testDownloadFile() throws IOException {
    String fileURL = "https://api.escuelajs.co/api/v1/files/27bf.txt";

    // Send GET request to the file URL
    Response resp = given()
            .when()
            .get(fileURL);

    if (resp.getStatusCode() == 200) {
        File downloadedFile = new File("downloads/27bf_downloaded1.txt");
      
        try (FileOutputStream fos = new FileOutputStream(downloadedFile)) {
            fos.write(resp.asByteArray());
            System.out.println(" File downloaded");
        }
    } else {
        System.out.println("Download failed");
    }
}
}