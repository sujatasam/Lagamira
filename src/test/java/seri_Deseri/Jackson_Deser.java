package seri_Deseri;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ra_POJO.Reqres_POJO;

public class Jackson_Deser {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		ObjectMapper om = new ObjectMapper();
RA_POJO.Reqres_POJO des = om.readValue(new File("./src/test/resources/jacksonSerilization.json"), Reqres_POJO.class);
		
		System.out.println(des.getName());
		System.out.println(des.getJob());
	}

}

