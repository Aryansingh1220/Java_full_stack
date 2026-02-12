package extra;

public class Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		int product=1;
		int k=20;
		for(int i=1;i<=k;i++) {
			if(k%i==0) {
				sum+=i;
				product*=i;
			}
		}
		System.out.println("sum : "+sum);
		System.out.println("Product : "+product);
		
	}

}
