package core;

import java.util.Scanner;

public class UserArray {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of the array");
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		
		for(int i=0; i<size;i++) {
			System.out.println("Enter the array elements: ");
			arr[i] =  sc.nextInt();
		}
		
		for(int i=0;i<size;i++) {
			for(int j=1; j<size;j++) {
				int sum = arr[i]+arr[j];
				if(sum == 50) {
					System.out.println(arr[i]+ " + "+ arr[j]+ " = "+sum);
				}
			}
		}
	}
}