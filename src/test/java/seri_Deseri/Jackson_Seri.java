package seri_Deseri;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.*;
import ra_POJO.Reqres_POJO;

public class Jackson_Seri {
public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	Reqres_POJO req = new Reqres_POJO("Pooja", "TE");
	ObjectMapper om = new ObjectMapper();
	om.writeValue(new File("./src/test/resources/jacksonSerilization.json"), req);
	System.out.println("==seri==");
}
}
