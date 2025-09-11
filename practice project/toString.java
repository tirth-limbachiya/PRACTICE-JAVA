package core;

class student{
	String name = "sidhu";
	private int id = 101;
	
	public int getID() {
		return id;
	}
	
	//toString method used to string represent in object
	
	public String toString() {
		return "Name: "+name+" id: "+id;
	}
	
}

public class toString {
	public static void main(String[] args) {
		student s1 = new student();
		System.out.println("Name: "+s1.name);
		System.out.println("ID: " +s1.getID());
		
		System.out.println(s1);
	}
}