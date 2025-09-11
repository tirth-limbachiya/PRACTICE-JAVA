package CoreExercise;

import java.io.FileWriter;
import java.io.IOException;

public class FileWritter {
	public static void main(String[] args) {
		try {
			FileWriter myObj = new FileWriter("demo.txt");
			myObj.write("This is the file handling in java");
			myObj.write("\nFiles in java might be tricky, but it is fun enough!");
			myObj.close();
		} catch (IOException e) {
			System.out.println("an error ocurred");
			e.printStackTrace();
		}
	}
}