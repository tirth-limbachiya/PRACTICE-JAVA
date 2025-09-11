package CoreExercise;

import java.util.Scanner;

class ArithmeticEx{
	public static void print() throws ArithmeticException {
		int a = 10;
		int b = 0;
		try {
			int result = a/b;
			System.out.println("The result is: "+result);
		}catch(ArithmeticException e) {
			System.out.println("Error: "+e.getMessage());
		}
	}
}

class votes{
	public static void display() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your age: ");
		int age = sc.nextInt();
		if(age >=18) {
			System.out.println("You can vote now..");
		}else {
			throw new ArithmeticException("You can't vote now :)");
		}
	}
}

public class throwAndthrows {
	public static void main(String[] args) {
		ArithmeticEx.print();
		votes.display();
	}
}