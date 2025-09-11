package CoreExercise;

interface Animal{
	public void sound();
	public void sleep();
}

class Pig implements Animal{
	public void sound() {
		System.out.println("The pig says: wee wee");
	}
	public void sleep() {
		System.out.println("Zzzz..");
	}
}

class Cat implements Animal{
	public void sound() {
		System.out.println("The cat says: meow meow");
	}
	public void sleep() {
		System.out.println("Zzzz..");
	}
}

public class Interface2 {
	public static void main(String[] args) {
		Pig p1 = new Pig();
		p1.sound();
		p1.sleep();
		
		Cat c1 = new Cat();
		c1.sound();
		c1.sleep();
	}
}