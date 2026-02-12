package arrays;

public class Prog14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {1,45,87,0,3,0,34,0};
		int l=0;
		int r=arr.length-1;
		while(l<r) {
			if(arr[l]==0 && arr[r]!=0) {
				int temp=arr[l];
				arr[l]=arr[r];
				arr[r]=temp;
				l++;
				r--;
			}
			else if(arr[l]==0 && arr[r]==0) {
				r--;
			}
			else if(arr[l]!=0 && arr[r]==0) {
				l++;
			}
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
