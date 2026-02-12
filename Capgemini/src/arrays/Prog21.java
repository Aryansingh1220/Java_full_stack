package arrays;

public class Prog21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {1,2,3,4,5,6,7,8};
		int l=0;
		int r=arr.length-1;
		while(l<r) {
			if(arr[l]%2!=0 && arr[r]%2==0) {
				int temp=arr[l];
				arr[l]=arr[r];
				arr[r]=temp;
				l++;
				r--;
			}
			if(arr[l]%2==0 && arr[r]%2==0) {
				l++;
			}
			if(arr[l]%2!=0 && arr[r]%2!=0) {
				r--;
			}
			if(arr[l]%2==0 && arr[r]%2!=0) {
				l++;
				r--;
				
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}
