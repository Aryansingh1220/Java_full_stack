package arrays;

public class Prog12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {3,43,565,346,23,554};
		int n=arr.length;
		int sum=0;
		for(int i=0;i<n;i++) {
			sum+=arr[i];
		}
		System.out.println(sum/n);

	}

}
