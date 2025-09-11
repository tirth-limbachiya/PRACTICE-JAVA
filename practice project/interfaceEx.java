package core;

interface Animal1 {
	public void sound();

	public void eat();

	public void color();
}

class Dog1 implements Animal1 {
	public void sound() {
		System.out.println("dog barks");
	}

	public void eat() {
		System.out.println("dog eat meat and biscuits");
	}

	public void color() {
		System.out.println("Dog color is black");
	}
}

class Cats implements Animal1 {
	public void sound() {
		System.out.println("Cat make a sound meow");
	}

	public void eat() {
		System.out.println("cat eat a bread and milk");
	}

	public void color() {
		System.out.println("cat color is black and white");
	}
}

class Lion implements Animal1 {
	public void sound() {
		System.out.println("lions roar");
	}

	public void eat() {
		System.out.println("lions eat meat");
	}

	public void color() {
		System.out.println("lions color is brown");
	}
}

public class interfaceEx {
	public static void main(String[] args) {
		Animal1 cats = new Cats();
		Animal1 dogs = new Dog1();
		Animal1 lions = new Lion();

		cats.eat();
		cats.color();
		cats.sound();
		dogs.sound();
		dogs.eat();
		dogs.color();

		lions.sound();
		lions.eat();
		lions.color();
	}
}
