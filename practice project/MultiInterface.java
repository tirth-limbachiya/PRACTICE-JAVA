package CoreExercise;

interface intern1{
	public void display();
	public static void intern11() {
		System.out.println("This is the intern11");
	}
}

interface intern2{
	public void display();
	public static void intern22() {
		System.out.println("This is the intern22");
	}
}

interface intern3{
	public void display();
	public static void intern33() {
		System.out.println("This is the intern33");
	}
}

class allIntern implements intern1,intern2{
	public void display() {
		System.out.println("This is the multiple inheritance");
	}
}

public class MultiInterface {
	public static void main(String[] args) {
		allIntern myObj = new allIntern();
		myObj.display();
		
		intern1.intern11();
		intern2.intern22();
		intern3.intern33();
	}
}