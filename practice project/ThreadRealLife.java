package CoreExercise;

class videoStream extends Thread{
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("video is playing: "+i);
			try {
				Thread.sleep(2000);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class AudioPlay extends Thread{
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("Audio is play now: "+i);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadRealLife {
	public static void main(String[] args) {
		videoStream t1 = new videoStream();
		AudioPlay t2 = new AudioPlay();
		
		t1.start();
		t2.start();
		
		for(int i=0;i<5;i++) {
			System.out.println("🔔 Notification checked: "+i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}