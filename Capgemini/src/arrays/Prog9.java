package arrays;

public class Prog9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr={1,324,65,231,46,35,4,6,65,2354};
		int odd=0;
		for(int i=0;i<arr.length;i++) {
			if(i%2!=0) {
				odd++;
				System.out.println(arr[i]);
			}
		}
		System.out.println("Total even place elements are : "+odd);

	}

}
