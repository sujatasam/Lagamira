package day4;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import RA_POJO.Reqres_POJO;

public class JacksonSeri {
public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	
	Reqres_POJO reqpojo = new Reqres_POJO("Dhanush", "Test Engg");
	ObjectMapper om = new ObjectMapper();
	
	om.writeValue(new File("./src/test/resources/reqresPojo.json"), reqpojo);
	System.out.println("==Seri===");
}
}
