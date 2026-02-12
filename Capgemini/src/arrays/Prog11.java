package arrays;

public class Prog11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {1,2,53,-4,1-43,43,6,-99,-34};
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<0) {
				arr[i]=0;
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}
