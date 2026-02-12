package arrays;

public class Prog7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {1,33,2,234,5456,9,345,765,98743,76234,65,432,45};
		int countEven=0;
		int countOdd=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				countEven++;
			}
			else {
				countOdd++;
			}
		}
		System.out.println(countEven);
		System.out.println(countOdd);
		
	}

}
