package core;

public class Loops {
public static void main(String[] args) {
	for(int i=0; i<=5 ;i++) {
		System.out.println("i = "+i);
	}
	
	int w = 0;
	while(w < 5) {
		System.out.println(w);
		w++;
	}
	
	int d =0;
	do {
		System.out.println(d);
		d++;
	}while(d < 3);
}
}