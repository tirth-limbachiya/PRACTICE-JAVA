package core;

class A{
	A(){
		System.out.println("This is the class A");
	}
}

class B extends A{
	B(){
		System.out.println("This is the class B extends class A");
	}
}

class Animal{
	String name;
	void eat() {
		System.out.println(name+" is eating.");
	}
}

//child class
class Dog extends Animal{
	void bark() {
		System.out.println(name+" is barking");
	}
}

public class inheritance {
	public static void main(String[] args) {
		B b = new B();
		Dog d = new Dog();
		d.name="Bruno";
		d.bark();
		d.eat();
	}
}