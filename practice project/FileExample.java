package CoreExercise;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileReader;

public class FileExample {
	public static void main(String[] args) throws IOException {
		//create file object
		File file = new File("example.txt");
		
		//create file if it does not exist
		if(file.createNewFile()) {
			System.out.println("File created:"+file.getName());
		}else {
			System.out.println("File already exists.");
		}
		
		//write message to file
		FileWriter fw = new FileWriter(file);
		fw.write("Hello, this is a file handling example in java.\n");
		fw.write("we are writing data into file.");
		fw.close();
		
		//file reader
		FileReader reader = new FileReader(file);
        BufferedReader br = new BufferedReader(reader);
        String line;
        System.out.println("\nReading from file:");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
        reader.close();
	}
}