package CoreExercise;

import java.util.InputMismatchException;
import java.util.Scanner;

class divide{
	public void division() throws ArithmeticException, InputMismatchException{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number 1: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter number 2: ");
		int num2 = sc.nextInt();
		
		if(num2 > 0) {
			int result = num1/num2;
			System.out.println("result: "+result);
		}else {
			throw new ArithmeticException("number cannot divide by zero");
		}
	}
}

public class Exception2 {
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Enter the number a: ");
//		int a = sc.nextInt();
//		
//		System.out.println("Enter the number b: ");
//		int b = sc.nextInt();
//		
//		try {
//			int c = a/b;
//			System.out.println("result: "+c);
//		}catch(ArithmeticException e) {
//			System.out.println("numbers cannot divide by zero");
//		}catch(InputMismatchException e) {
//			System.out.println("numbers cannot divide by zero");
//		}finally {
//			System.out.println("finally block will executed everytime");
//		}
		divide MyObj = new divide();
		try {
			MyObj.division();
		}catch(ArithmeticException e) {
			System.out.println(e.getMessage());
		}catch(InputMismatchException e) {
			System.out.println("numeric value is not valid");
		};
	}
}