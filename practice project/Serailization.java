package CoreExercise;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class data implements Serializable{
	private String name;
	private String email;
	private String address;
	private int age;
	
	data(String name, String email, String address, int age){
		this.name = name;
		this.email = email;
		this.address = address;
		this.age = age;
	}
	
	public void display(){
		System.out.println("Hello "+name+" "+email+" "+address+" "+age);
	}
}

public class Serailization {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		data d1 = new data("jon snow", "jon123@gmail.com", "xyz street flod NYC", 21);
		
		//write data to file
		FileOutputStream fos = new FileOutputStream("ob.txt");
		
		//write object
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(d1);
		
		fos.close();
		oos.close();
		System.out.println("Object started is transfer");
		
		//deserialization
		
		//read file
		FileInputStream fis = new FileInputStream("ob.txt");
		
		ObjectInputStream ois = new ObjectInputStream(fis);
		
		data d2 = (data) ois.readObject(); 
		ois.close();
		fis.close();
		
		// Display deserialized data
		d2.display();
	}
}