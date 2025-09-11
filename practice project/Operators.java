package core;

public class Operators {
	public static void main(String[] args) {
		System.out.println("Operators");
		
//		1 Arithmetic => +,/,*,-,%
		System.out.println("Arithemtic Operators");
		System.out.println(1+2);
		System.out.println(1-2);
		System.out.println(10/5);
		System.out.println(5*2);
		System.out.println(1%2);
		
//		2. conditional => >, <, <=, >= , !=, ==
		System.out.println("conditional operators");
		System.out.println(10 > 20);
		System.out.println(10 < 20);
		System.out.println(10 <= 10);
		System.out.println(20 >= 21);
		System.out.println(20 != 10);
		
//		3. Assignment operators => =, +=, -=, *=, /=
		System.out.println("Assignment operators");
	
		int a = 10;
		System.out.println("a = " +a);
		
		a += 12; // a = a + 12
		System.out.println(a); //22
		
		a -= 10; // a = a -10
		System.out.println(a); //12
		
		a *= 2 ; //a = a * 2
		System.out.println(a); //24
		
		a /= 2; // a = a / 2;
		System.out.println(a); //12
		
		int b = 2;
		
		b += a; //b = b +a;
		System.out.println(b);
		
//		4. unary => ++,--

		System.out.println("Unary operators");
		
		int i = 2;
		++i; //i = i +1
		System.out.println(i);
		
		--i;
		System.out.println(i);
		
		int post = 2;
		
		int result = post++;
		System.out.println(result);
		
		result = post--;
		System.out.println(result);
		
//		5. Logical operator => && , || , !
		
		System.out.println("Logical operator");
		int x = 10;
		int y = 10;
		System.out.println(x >= y && x <= y);
		System.out.println(x < y || x >= y);
		System.out.println(!(x > 5));
		System.out.println(!(x > 20));
	}
}