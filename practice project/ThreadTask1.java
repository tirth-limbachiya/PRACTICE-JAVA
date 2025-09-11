package CoreExercise;

class myThreads extends Thread{
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println("The number is: "+i);
		}
	}
}

class Alphabets implements Runnable{
	public void run() {
		for(char c='A'; c <= 'J'; c++) {
			System.out.println(c);
		}
	}
}

public class ThreadTask1 {
	public static void main(String[] args) {
		myThreads t1 = new myThreads();
		t1.start();
		
		Alphabets myObj = new Alphabets();
		Thread myThread = new Thread(myObj);
		myThread.start();
	}
}