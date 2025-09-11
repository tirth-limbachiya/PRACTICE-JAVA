package core;

interface A1{
	public void run();
}

interface B1{
	public void run();
}

class C implements A1,B1{
	public void run() {
		System.out.println("C call a run methods");
	}
}

public class multipleInterface {
	public static void main(String[] args) {
		C obj = new C();
		obj.run();
	}
}