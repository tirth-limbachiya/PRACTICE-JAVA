package CoreExercise;

interface Cars{
	public void start();
}

class ElectricCar implements Cars{
	public void start() {
		System.out.println("Electric car is started");
	}
}

class petrolCar implements Cars{
	public void start() {
		System.out.println("petrol car is started");
	}
}

public class interfaceExample {
	public static void main(String[] args) {
		Cars tesla = new ElectricCar();
		Cars fortuner = new petrolCar();
		
		tesla.start();
		fortuner.start();
	}
}