package arrays;

public class Prog13 {
	public static void main(String[] args) {
		int[]arr= {1,3,4,5,234,343,523,45,34};
		int n=45;
		for(int i=0;i<arr.length;i++) {
			if(n==arr[i]) {
				System.out.println(n+" is present at "+i);
			}
		}
	}

}
