package core;

import java.util.Scanner;

public class Exceptions {
	
	public static void divisiondemo(int dividend, int divisor) throws ArithmeticException {
		int result = dividend/divisor;
		System.out.println("The result is: "+result);
	}
	
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int dividend = sc.nextInt();
//		int divisor = sc.nextInt();
//		try {
//			int result = dividend / divisor;
//			System.out.println("Your answer is: "+result);
//		}catch(ArithmeticException e) {
//			System.out.println(e.getMessage());
//		}

		//multiple try catch
//		int arr[] = new int[5];
//		try {
//			arr[6] = 10 / 0;
//		} catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
//			System.out.println(e.getMessage());
//		}
		
		//throw 
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age");
		int age = sc.nextInt();
		if(age >= 18) {
			System.out.println("You can vote.");
		}else {
			throw new RuntimeException("Sorry you can't vote :)");
		}
		
		divisiondemo(10,0);
	}
}