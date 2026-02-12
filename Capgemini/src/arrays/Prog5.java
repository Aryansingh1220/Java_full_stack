package arrays;

public class Prog5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {1,23,4,756,897432,64};
		int max=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i+1]>arr[i]) {
				max=arr[i+1];
			}
		}
		System.out.println(max);
	}

}
