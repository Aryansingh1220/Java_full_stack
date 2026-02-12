package extra;

public class PrimeInRange {

	public static void main(String[] args) {
		int n=2;
		int m=20;
		int count=0;
		for(int x=n;x<=m;x++) {
			 boolean isPrime = true;
	            if (x < 2) {
	                isPrime = false;
	            } else {
	                for (int i = 2; i <= x / 2; i++) {
	                    if (x % i == 0) {	
	                        isPrime = false;
	                        break;
	                    }
	                }
	            }

	            if (isPrime) {
	                System.out.println(x);
	                count++;
	            }

		}
		System.out.println(count);
	}

}
