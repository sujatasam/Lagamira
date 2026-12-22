package seri_Deseri;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
class Game implements Serializable{
 String name;
 int level;
 long score;
 int life;
 Game(){}
public Game(String name, int level, long score, int life) {
	super();
	this.name = name;
	this.level = level;
	this.score = score;
	this.life = life;
}
}
public class CandyCrush_Seri {
 public static void main(String[] args) throws IOException {
	 Game game1 = new Game("Jay", 10, 1000, 8);
	 FileOutputStream fos = new FileOutputStream("./src/test/resources/game2.txt");
	 ObjectOutputStream oos = new ObjectOutputStream(fos);
	 oos.writeObject(game1);
	 System.out.println("==Seri==");
}}
