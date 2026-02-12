package arrays;

public class Prog17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[]arr= {1,1234,2343,23,4,1225,5123,22};
		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
				if(arr[j]>arr[i]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}
