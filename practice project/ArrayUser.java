package core;
import java.util.Scanner;

public class ArrayUser {
	public static void main(String[] args) {
		System.out.println("Enetr the numbers of the array");
		Scanner sc = new Scanner(System.in);
		
		int size = sc.nextInt();
		
		int[] arr = new int[size]; //Decalre a array
		
		//loop to input value
		for(int i=0; i<size;i++) {
			arr[i] = sc.nextInt();
		}
		
		//print the array
		for(int i=0;i<size;i++) {
			System.out.println("Element at index "+i+":"+arr[i]);
		}
		
		//minimum numbers
		int mini = arr[0];
		for(int i = 1; i < size; i++) {
			if(arr[i] <mini) {
				mini = arr[i];
			}
		}
		
		int max = arr[0];
		for(int i=0;i<size;i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("\nMinimum number: " + mini);
		System.out.println("Maximum number: " + max);	
	}
}