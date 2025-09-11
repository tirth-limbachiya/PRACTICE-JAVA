package core;
import java.util.Scanner;

class SquareRoot{
	public void square(int number) {
		int result = number * number;
		System.out.println("The number square root is : "+result);
	}
}

public class task1 {
	public static void main(String[] args) {
		System.out.println("Enter the number");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		SquareRoot myObj = new SquareRoot();
		myObj.square(number);
	}
}