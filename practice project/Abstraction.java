package CoreExercise;

abstract class Car{
	public void start() {
		System.out.println("The car is started");
	}
	
	abstract public void fueltype();
	abstract public void brand();
	public void stop() {
		System.out.println("The car is stoped");
	}
}

class nexon extends Car{
	public void fueltype() {
		System.out.println("The nexon fuel type is Diesel");
	}
	public void brand() {
		System.out.println("The nexon is tata product");
	}
}

class fortuner extends Car{
	public void fueltype() {
		System.out.println("Fortuner fuel type is Petrol");
	}
	public void brand() {
		System.out.println("Fortuner is a toyota product");
	}
}

public class Abstraction {
	public static void main(String[] args) {
		nexon c1 = new nexon();
		c1.start();
		c1.brand();
		c1.fueltype();
		c1.stop();
		
		fortuner c2 = new fortuner();
		c2.start();
		c2.brand();
		c2.fueltype();
		c2.stop();
	}
}