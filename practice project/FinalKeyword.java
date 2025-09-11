package core;

class ParentUser{
	public final void getName() {
		System.out.println("The name is karan");
	}
}

class User extends ParentUser{
	final String name = "sidhu";
//	public void updateName() {
//		this.name = "Sidhu moosewala";
//	}
	
//	public void getName() {
//		System.out.println("The name is divine");
//	}
}

public class FinalKeyword {
	public static void main(String[] args) {
		User u1 = new User();
		System.out.println(u1.name);
//		u1.updateName();
		System.out.println("Updated name is: "+u1.name);
		u1.getName();
		
	}
}