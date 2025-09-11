package CoreExercise;

public class ExceptionExample {
	public static void main(String[] args) {
//		int arr[] = {1,2,3};
//		try {
//			System.out.println(arr[4]);
//		}catch(ArrayIndexOutOfBoundsException e) {
//			System.out.println(e.getMessage());
//		}
//		System.out.println("out of the block");
		
		int a = 10;
		int b = 5;
		
		try {
			int result = a/b;
			System.out.println(result);
		}catch(ArithmeticException e) {
			System.out.println("Error you can not divide 0 value");
		}finally {
			System.out.println("Program Continue");
		}
	}
}