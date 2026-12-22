package day4;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class GameCandY implements Serializable{
	String name;
	int level;
	int scores;
	int life;
	public GameCandY(String name, int level, int scores, int life) {
		super();
		this.name = name;
		this.level = level;
		this.scores = scores;
		this.life = life;
	}
}
public class Seri_Game {
	public static void main(String[] args) throws IOException {
		GameCandY game = new GameCandY("Lakshmi", 25, 1500, 10);
		
		FileOutputStream fos = new FileOutputStream("./gamecc.txt");
	    ObjectOutputStream oos = new ObjectOutputStream(fos);
	    oos.writeObject(game);
	    System.out.println("===Playing===");
	}

}
