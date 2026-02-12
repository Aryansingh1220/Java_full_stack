package extra;

public class PrefectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
//		int product=1;
		int k=6;
		for(int i=1;i<=k/2;i++) {
			if(k%i==0) {
				sum+=i;
//				product*=i;
			}
		}
		if(sum==k) {
			System.out.println("Prefect number");
		}
		else {
			System.out.println("NO Prefect number");
		}

	}

}
