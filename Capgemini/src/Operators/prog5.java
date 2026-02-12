package Operators;

public class prog5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int totalDays=30;
		int Attendance=26;
		double percentage=(double)((26*100)/totalDays);
		String isEligible=Attendance>=25 ?"Eligible":"Not Eligible";
		System.out.println(percentage + " " + isEligible);

	}

}
