package CoreExercise;

import java.util.Scanner;

public class ArrayUserInput {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size fo the array");
		//store a array size
		int size = sc.nextInt();
		
		//create a array
		int[] arr = new int[size];
		
		//take a user input
		for(int i=0;i<size;i++) {
			arr[i] = sc.nextInt();
		}
		
		
		//print the array
		for(int i=0; i<size;i++) {
			System.out.println(i+" : "+arr[i]);
		}
	}
}