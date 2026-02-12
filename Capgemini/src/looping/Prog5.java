package looping;

public class Prog5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=30;
		int sum1=0;
		int sum2=0;
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				sum1+=i;
			}
			else {
				sum2+=i;
			}
		}
		System.out.println("Even sum : "+sum1);
		System.out.println("Odd sum : "+sum2);

	}

}
