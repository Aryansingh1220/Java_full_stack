package object;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online

class Indx {
 public static void main(String[] args) {
     // System.out.println("Try programiz.pro");
    int[] nums = {5,7,7,8,8,10};
    int target=8;
     int[] arr=new int[2];
int start=0;
int end=nums.length-1;
while(start<end){
int mid=(start+end)/2;
if(nums[mid]==target){
if(nums[mid-1]<target){
 arr[0]=mid;
}
else if(nums[mid-1]==target){
 arr[0]=mid-1;
 
}
if(nums[mid+1]==target){
 arr[1]=mid+1;
}

}
else if(nums[mid]<target){
 start=mid+1;
 
 
}
else if(nums[mid]>target){
 end=mid;
}
else{
 arr[0]=-1;
 arr[1]=-1;
}
}
for(int i=0;i<arr.length;i++){
 System.out.println(arr[i]);
}

 }
}
