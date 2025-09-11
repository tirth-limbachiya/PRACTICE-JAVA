package core;

class access{
	private int age;
	private String name;
	
	public void setAge(int a) {
		age = a;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setName(String n)
	{
		name = n;
	}
	public String getName()
	{
		return name;
	}
	
	//toString method provides a string representation of object
	public String toString() {
		return "Hello "+name;
	}
}

public class Encapsulation {
	public static void main(String[] args) {
		access obj = new access();
//		System.out.println("Name: "+obj.getName());
//		System.out.println("Age: "+obj.getAge());
		obj.setName("Jinay");
		obj.setAge(20);
		
		System.out.println("Name: "+obj.getName());
		System.out.println("Age: "+obj.getAge());
		
		System.out.println(obj);
	}
}