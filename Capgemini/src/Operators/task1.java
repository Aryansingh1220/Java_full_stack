package Operators;

public class task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int marks = 45;
	        int attendance = 80;
	        boolean pass = (marks >= 40 && attendance > 75);
	        marks += pass ? 5 : 0;
	        System.out.println("Q1 Result: " + (pass ? "Pass" : "Fail") + ", Marks: " + marks);


	}

}
