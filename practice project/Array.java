package core;

public class Array {
	public static void main(String[] args) {
		int[] numbers = {1,2,3,6,7,8};
		
		//Accessing elements
		System.out.println(numbers[0]);
		System.out.println(numbers[1]);
		System.out.println(numbers[3]);
		
		//Looping through the array
		for(int i=0; i<numbers.length;i++) {
			System.out.println("Element at index "+i+ ": "+numbers[i]);
		}
	}
}