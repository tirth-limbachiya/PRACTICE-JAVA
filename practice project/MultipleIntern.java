package CoreExercise;

interface FirstInternFace{
	public void myMethod();
}

interface SecondInternFace{
	public void myOtherMethod();
}

class DemoClass implements FirstInternFace, SecondInternFace{
	public void myMethod() {
		System.out.println("Some text...");
	}
	public void myOtherMethod() {
		System.out.println("Some other text...");
	}
}

public class MultipleIntern {
	public static void main(String[] args) {
		DemoClass d1 = new DemoClass();
		d1.myMethod();
		d1.myOtherMethod();
	}
}