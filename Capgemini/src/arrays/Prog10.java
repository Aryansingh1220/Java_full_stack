package arrays;

public class Prog10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr={1,324,65,231,46,35,4,6,65,2354};
		int even=0;
		int odd=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even+=arr[i];
				
			}
			else {
				odd+=arr[i];
			}
		}
		System.out.println("Total even elements are : "+even);
		System.out.println("Total odd elements are : "+odd);

	}

}
