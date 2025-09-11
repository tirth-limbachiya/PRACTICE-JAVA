package core;
import java.util.Scanner;

public class UserInput {
	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("Enetr the age");
		int age = obj.nextInt();
//		System.out.println("You are a "+age+" years old");
		
		if(age >= 18) {
			System.out.println("You can go to the  party");
		}else {
			System.out.println("you can't go to the party");
		}
		
		
		System.out.println("Enter the first number");
		int num1 = obj.nextInt();
		
		System.out.println("Enter the second number");
		int num2 = obj.nextInt();
		
		int result = num1+num2;
		
		System.out.println("The sum of the two numbers is: "+result);
		
		System.out.println("Enter the your name salary and age");
		
		java.lang.String name = obj.next();
		
		int age1 = obj.nextInt();
		
		double salary = obj.nextDouble();
		
//		output by user
		
		System.out.println("Name :"+name);
		System.out.println("age : "+age1);
		System.out.println("salary: "+salary);
		
		
		
	}
}