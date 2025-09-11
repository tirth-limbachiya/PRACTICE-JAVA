package core;

class myThread extends Thread{
	public void run() {
		for(int i=0; i<4;i++) {
			System.out.println("Thread is running: "+i);
			
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadDemo {
	public static void main(String[] args) {
		myThread t1 = new myThread();
		t1.start();
		
		for(int i=0; i<4;i++) {
			System.out.println("Main Thread: "+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}