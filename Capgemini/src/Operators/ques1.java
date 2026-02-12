package Operators;

public class ques1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks=89;
		int income=400000;
		boolean nccCer=true;
		boolean quota=false;
		System.out.println((marks>=85&&income>=300000 &&(nccCer || quota))? "Eligible" : "Not eligible");
	}

}
