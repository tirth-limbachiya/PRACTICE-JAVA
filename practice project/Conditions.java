package core;

public class Conditions {
	public static void main(String[] args) {
		
		int a = 20;
		int b = 10;
		
		//1. if else 
		
		if(a >= b) {
			System.out.println("a is greter than b");
		}else {
			System.out.println("b is greter than a");
		}
		
//		2. nested if
		int age = 25;
		
		if(age >= 18) {
			if(age <= 60) {
				System.out.println("You can donate a blood");
			}else {
				System.out.println("age is greter than 18 but not less than 60");
			}
		}else {
			System.out.println("you can not eligible for donate blood");
		}
		
//		3. else if
		int m = 92;
		if(m < 35) {
			System.out.println("Fail");
		}else if(m >= 35 && m <= 60) {
			System.out.println("Pass Class");
		}else if(m >= 61 && m <= 71) {
			System.out.println("C Class");
		}else if(m >= 71 && m<=81) {
			System.out.println("B Class");
		}else if(m >= 81 && m <= 91) {
			System.out.println("A Class");
		}else if(m >= 91 && m <= 100) {
			System.out.println("A+ Class");
		}else {
			System.out.println("Invalid Input");
		}
		
//		4. switch case
		System.out.println("1.English 2.Hindi 3.Gujrati");
		int c = 3;
		switch(c) {
		case 1 :
			System.out.println("You selected english");
			break;
		case 2 :
			System.out.println("You selected hindi");
			break;
		case 3 :
			System.out.println("You selected gujrati");
			break;
			
			default : 
				System.out.println("Invalied Input");
		}
	}
}