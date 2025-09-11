package CoreExercise;

import java.util.Scanner;

public class Exception {
	public static void main(String[] args) {
//		int[] numbers = {1,2,3};
//		try {
//			System.out.println(numbers[4]);
//		}catch(ArrayIndexOutOfBoundsException e) {
//			System.out.println(e.getMessage());
//		}finally {
//			System.out.println("The 'try catch' is finished");
//		}
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age: ");
		int age = sc.nextInt();
		if(age >= 18) {
			System.out.println("You can vote..");
		}else {
			throw new ArithmeticException("You can't vote");
		}
	}
}