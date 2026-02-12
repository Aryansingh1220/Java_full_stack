package arrays;

public class Prog15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {15,1,4,23,1,1,3,2435};
		int n=1;
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==n) {
				count++;
			}
		}
		System.out.println(count);

	}

}
