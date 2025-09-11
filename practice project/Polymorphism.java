package core;

//Polymorphism  means many forms
//1.compile time same name but different parameters 
//2.Runtime

//compile time 
class MathUtils {
	int add(int x, int y) {
		return x + y;
	}

	double add(double x, double y) {
		return x + y;
	}

	int add(int x, int y, int z) {
		return x + y + z;
	}
}

//Runtime methos that define alrady define superclass.

class Animals{
	void sound() {
		System.out.println("all animal have a different voice");
	}
}

class Dogs extends Animals{
	void sound() {
		System.out.println("dog barks");
	}
}

class Cat extends Dogs{
	void sound() {
		System.out.println("Cat meows");
	}
}

public class Polymorphism {
	public static void main(String[] args) {
		MathUtils myObj = new MathUtils();
		int sum1 = myObj.add(10, 10);
		double sum2 = myObj.add(10211, 11223);
		int sum3 = myObj.add(1, 2, 3);

		System.out.println("sum of this number: "+sum1);
		System.out.println("sum of this number: "+sum2);
		System.out.println("sum of this number: "+sum3);
		
		Animals a = new Animals();
		a.sound();
		
		Dogs d = new Dogs();
		d.sound();
		
		Cat c = new Cat();
		c.sound();
		
	}
}