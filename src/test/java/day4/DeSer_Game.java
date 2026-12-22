package day4;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSer_Game {
public static void main(String[] args) throws IOException, ClassNotFoundException {
	FileInputStream fis = new FileInputStream("./gamecc.txt");
	ObjectInputStream ois = new ObjectInputStream(fis);
	GameCandY gc = (GameCandY)ois.readObject();
	
	System.out.println(gc.level);
	System.out.println(gc.name);
	System.out.println(gc.scores);
	System.out.println(gc.life);
}
}
