package core;

class myRunnable implements Runnable {
	public void run() {
		for (int i = 0; i < 4; i++) {
			System.out.println("Runnable Thread: " + i);
			try {
				Thread.sleep(400);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadRunnableDemo {
	public static void main(String[] args) {
		myRunnable myObj = new myRunnable();
		Thread t1 = new Thread(myObj);
		t1.start();
		for (int i = 1; i <= 5; i++) {
			System.out.println("Main Thread: " + i);
			try {
				Thread.sleep(500);
			} catch (Exception e) {
			}
		}
	}
}