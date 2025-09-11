package CoreExercise;

interface interns1{
	public void display();
	public static void intern11() {
		System.out.println("This is the intern1");
	}
}

interface interns2{
	public void display();
	public static void intern22() {
		System.out.println("This is the intern2");
	}
}

class XYZs implements interns1,interns2{
	public void display() {
		System.out.println("This is the XYZ class ");
	}
}

public class multiIntern {
	public static void main(String[] args) {
		XYZs x = new XYZs();
		x.display();
		
		interns1.intern11();
		interns2.intern22();
	}
}