package Operators;

public class task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int rating = 4;
	        int experience = 6;
	        boolean disciplinary = false;
	        double salary = 50000;
	        boolean eligible = (rating > 3 && experience > 5 && !disciplinary);
	        salary += eligible ? 5000 : 0;
	        System.out.println("Q3 Salary: " + salary);


	}

}
