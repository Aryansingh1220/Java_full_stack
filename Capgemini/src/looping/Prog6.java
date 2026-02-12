package looping;

public class Prog6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=3;
		while(n<=5) {
			System.out.println("Table of "+n);
			for(int i=1;i<=10;i++) {
				System.out.println(n*i);
			}
			n++;
		}

	}

}
