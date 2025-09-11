package CoreExercise;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;

public class FileHandlingDemo {
	public static void main(String[] args) throws IOException {
		File file = new File("data.txt");

		// create new file;
		try {
			if (file.createNewFile()) {
				System.out.println("File created: " + file.getName());
			}
		} catch (IOException e) {
			System.out.println("error ocurred");
			e.printStackTrace();
		}
		
		//write some message
		String message = "Hello This is the file handling in java";
		
		FileWriter fw = new FileWriter(file);
		fw.write(message);
		fw.write("\nin java file handling is usefull");
		fw.close();
		
		//read some message
		FileReader fr = new FileReader(file);
		BufferedReader bf = new BufferedReader(fr);
		
		String line;
		while((line = bf.readLine()) != null) {
			System.out.println(line);
		}
		bf.close();
	}
}