package CoreExercise;

import java.io.FileReader;
import java.io.IOException;

public class ExceptionSimpleEx {
	public static void main(String[] args) {
		//Arithmetic Exception
		try {
			int a = 10 /0;
			System.out.println("The result is: "+a);
		}catch(ArithmeticException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
//		ArrayIndexOutOfBoundsException
		try {
			int[] arr = {1,2,3,4};
			System.out.println(arr[8]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
//		NullPointerException
		String name = null;
		try {
			System.out.println(name.length());
		}catch(NullPointerException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
		//NumberFormatException
		String name2 = "abc";
		try {
			int num = Integer.parseInt(name2);
		}catch(NumberFormatException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
		//IOEXCEPTION (Checked Exception) compile time
		
		try {
			FileReader fr = new FileReader("text.txt");
		}catch(IOException e) {
			System.out.println("Error: file not found"+e.getMessage());
		}
	}
}