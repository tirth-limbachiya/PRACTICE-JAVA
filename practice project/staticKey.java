package core;

class Students{
	
	static {
		System.out.println("Hello dear students \n");
	}
	
	//static variable example
	String name;
	int id;
	static String collegeName;
	
	public void setName(String name) {
		this.name = name;
	}
	public void setID(int id) {
		this.id = id;
	}
	public void setCollegeName(String CollegeName) {
		this.collegeName = CollegeName;
	}
	
	//getter method in java
	public String getName() {
		return name;
	}
	public int getID() {
		return id;
	}
	public String getCollegeName() {
		return collegeName;
	}
	
	//change college name with static method example
	public static void changeCollege(String newCollege) {
		collegeName=newCollege;
	}
}

public class staticKey {
	public static void main(String[] args) {
		Students s1 = new Students();
		s1.setName("Luffy");
		s1.setID(101);
		s1.setCollegeName("Cambridge Univercity");
		
		System.out.println("Name: "+s1.getName());
		System.out.println("ID: "+s1.getID());
//		System.out.println("College: "+s1.getCollegeName());
		System.out.println("College: "+Students.collegeName);
		
		
		//change college name;
		Students.changeCollege("Oxford university");
		
		Students s2 = new Students();
		s2.setName("zoro");
		s2.setID(102);
//		s2.setCollegeName("Cambridge Univercity");
		
		System.out.println("\nName: "+s2.getName());
		System.out.println("ID: "+s2.getID());
//		System.out.println("College: "+s2.getCollegeName());
		System.out.println("College: "+s2.getCollegeName());
	}
}