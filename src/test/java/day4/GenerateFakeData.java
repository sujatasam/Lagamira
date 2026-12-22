package day4;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class GenerateFakeData {
@Test

public void sampleTest() {
	Faker faker = new Faker();
	String Name = faker.name().firstName();
	faker.name().lastName();
	faker.internet().emailAddress();
	faker.internet().safeEmailAddress();
	faker.internet().password();
	faker.address().city();
	faker.book().author();
	faker.book().title();
	
	//System.out.println(faker.funnyName());
	System.out.println(faker.nation().language());
    
	//System.out.println(faker.nation().capitalCity());
	//System.out.println(faker.internet().ipV4Address());
	//System.out.println(faker.numerify(Name));
	
}
}
