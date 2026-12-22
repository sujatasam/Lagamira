package seri_Deseri;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Game_Deseri {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis = new FileInputStream("./src/test/resources/game2.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Game cs = (Game)ois.readObject();
		
		System.out.println(cs.name);
		System.out.println(cs.level);
		System.out.println(cs.life);
		System.out.println(cs.score);
	}

}

//serialization - converting an object into byte format that can be store and transfer
//deserialization - converting byte format into an object
