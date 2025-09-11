package core;

class Human{
	
	int age;
	String name;
	
	Human(){
		
		age = 21;
		name = "lorem";
		
		System.out.println("in default Constructor. :)");
	}
	
	Human(int age,String name){
		this.age = age;
		this.name = name;
		System.out.println("Hello "+name+" You are a "+age+" years old");
	}
	
}

public class Constructor {
	public static void main(String[] args) {
		Human MyObj = new Human();
		Human MyObj2 = new Human(20,"Jinay");
	}
}