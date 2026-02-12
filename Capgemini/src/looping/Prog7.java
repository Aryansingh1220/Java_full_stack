package looping;

public class Prog7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int temp=50;
		while(temp<=100) {
			System.out.println("Working fine : "+temp);
			temp++;
			if(temp>100) {
				System.out.println("Alert Warning temperature is going high and system is stoping down");
			}
		}

	}

}
