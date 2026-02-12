package extra;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=36;
		int count=0;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==0) {
			System.out.println("Prime");
		}
		else {
			System.out.println("Composite");
		}

	}

}
