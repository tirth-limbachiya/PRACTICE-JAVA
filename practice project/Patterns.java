package core;

public class Patterns {
	public static void main(String[] args) {
		for(int i=1; i<=4;i++) { //rows
			for(int j=1; j<=i ;j++) { //colums
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println();
		
		//rows 6; columns 6;
		for(int i=1; i <= 6;i++) {
			for(int j=6; j>=i;j--) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println();
		
		//rows start with 6 and column one by one increace
		
		for(int i=1; i<=5;i++) { //rows
			for(int k=4; k >=i;k--) { //space
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {//column
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println();
//		
		for(int i=1; i<=5;i++) {
			for(int k=1; k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=5; j>=i;j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println();
		
		
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		
		System.out.println();
		
		int m=5;
		
		for(int i=1; i<=5;i++) {
			for(int k=2; k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=m; j>=1;j--) {
				System.out.print(j+" ");
				
			}
			m--;
			
			System.out.println();
		}
		
		System.out.println();
		
		char letter = 'A';
		for(int i=1; i<=5;i++) {
			for(int j=1; j<=i;j++) {
				System.out.print(letter++ +" ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		char alpha = 'a';
		for(int i=1; i<=4;i++) {
			for(int k=3; k>=i;k--) {
				System.out.print(" ");
			}
			for(int j=1; j<=i;j++) {
				System.out.print(alpha++ +" ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		char alpha2 = 'a';
		for(int i=1; i<=4;i++) {
			for(int k=1; k<=i;k++) {
				System.out.print(" ");
			}
			for(int j=5; j>=i;j--) {
				System.out.print(alpha2++ +" ");
			}
			System.out.println();
		}
		
		System.out.println();
		
		int counter = 1;
		for(int i=1; i<=4;i++) {
			for(int k=5;k>=i;k--) {
				System.out.print(" ");
			}
			for(int j=1; j<=i;j++) {
				System.out.print(counter++ +" ");
			}
			System.out.println();
		}
	}
} 

