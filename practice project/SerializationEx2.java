package CoreExercise;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class employe implements Serializable{
	
	private String name;
	private int age;
	
	employe(String name, int age){
		this.name = name;
		this.age = age;
	}
	
	public void display() {
		System.out.println("Hello "+name+" you are a "+age+" years old");
	}
}

public class SerializationEx2 {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		employe e1 = new employe("Luffy",23);
		
		//write a bytes into file
		FileOutputStream fos = new FileOutputStream("demo1.txt");
		
		//converts a object into bytes and send to file
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		
		oos.writeObject(e1);
		fos.close();
		oos.close();
		
		//deserializations
		FileInputStream fis = new FileInputStream("demo1.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		employe e2 = (employe)ois.readObject();
		
		fis.close();
		ois.close();
		
		System.out.println("object has been deserialized (read from file)");
		e2.display();
	}
}