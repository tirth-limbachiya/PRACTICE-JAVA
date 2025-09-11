package core;

public class TypeCasting {
	public static void main(String[] args) {
		
//		implicit Converts a smaller type to a larger type (automatically).
		int x = 10;
		double b = x;
		System.out.println(b);
		
//		explicit casting convert a larger type to smaller type
		double d = 202.23;
		int y = (int)d;
		System.out.println(y);
		
		String s = "12";
		int s_int = Integer.parseInt(s);
		System.out.println(s_int);
		
	}
}