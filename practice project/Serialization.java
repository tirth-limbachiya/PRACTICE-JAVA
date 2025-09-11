package core;

import java.io.Serializable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;

class students implements Serializable{
	private String name;
	private int age;
	
	students(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public void display() {
		System.out.println("Hello "+name+" you are a "+age+" years old");
	}
}

public class Serialization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		students s1 = new students("Luffy",21);
		
		//used to write binary data into file
		FileOutputStream fos = new FileOutputStream("serial.txt");
		
		//used to write object into file
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(s1);
		
		fos.close();
		oos.close();
		
		System.out.println("Object has been serialized (saved into file)");
		
		//step 2 Deserialization (reading object from file)
		
		FileInputStream fis = new FileInputStream("serial.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		
		students s2 =(students) ois.readObject();
		fis.close();
		ois.close();
		
		System.out.println("object has been deserialized (read from file)");
		s2.display();
	}
}