package day4;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import RA_POJO.Reqres_POJO;

public class JackSon_Deser {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
	ObjectMapper obj = new ObjectMapper();
	Reqres_POJO pojo = obj.readValue(new File("./src/test/resources/reqresPojo.json"), Reqres_POJO.class);

	System.out.println(pojo.getName());
	System.out.println(pojo.getJob());
	}

}
