package core;

class myClass{
	public void myFun() {
		System.out.println("Hello java");
	}
}

class Car{
	public void model() {
		System.out.println("Volvo xc60");
		System.out.println("Toyota Fortuner");
	}
}

public class ClassObject {
	public static void main(String[] args) {
		myClass myObj = new myClass();
		myObj.myFun();
		
		Car myCar = new Car();
		myCar.model();
	}
}