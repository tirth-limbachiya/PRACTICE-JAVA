package core;

class animals{
//to invoke a parent class variable
	String color = "Animal color is white";
	
	//to invoke a parent class method
	public void eat() {
		System.out.println("eating...");
	}
	
	//to invoke a parent constructor
	animals(){
		System.out.println("animals created..");
	}
}

class dogs extends animals{
	String color = "Dog color is black";
	
	
	//constructor
	dogs(){
		super();
		System.out.println("dog was created");
	}
	
	//method
	public void eat() {
		System.out.println("dogs eating breads");
	}
	
	//method
	public void printColor() {
		System.out.println(color);
		System.out.println(super.color);
		super.eat();
		eat();
	}
}

public class superKeyword {
	public static void main(String[] args) {
		dogs d = new dogs();
		d.printColor();
	}
}