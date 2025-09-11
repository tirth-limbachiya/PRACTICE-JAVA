package CoreExercise;

class myThread extends Thread {
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Thread is under process: " + i);
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadDemo2 {
	public static void main(String[] args) {
		myThread t1 = new myThread();
		t1.start();
		
		for(int i=0;i<3;i++) {
			System.out.println("This is the main thread: "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
}