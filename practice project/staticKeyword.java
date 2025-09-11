package CoreExercise;

class staticExample{
	String name;
	int id;
	static String company;
	
	public void display() {
		System.out.println("Name : "+name);
		System.out.println("Id : "+id);
		System.out.println("company : "+company);
	}
	
	public static void print() {
		System.out.println("This is the static method");
		System.out.println("static method called a class name not create object");
	}
}

public class staticKeyword {
	public static void main(String[] args) {
		staticExample s1 = new staticExample();
		s1.name = "Luffy";
		s1.id = 101;
		
		staticExample.company = "TCS";
		
		s1.display();
		
		staticExample s2 = new staticExample();
		s2.name = "zoro";
		s2.id = 102;
		
		s2.display();
		
		staticExample.print();
	}
}