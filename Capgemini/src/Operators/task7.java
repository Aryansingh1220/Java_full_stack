package Operators;

public class task7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int stock = 5;
	        boolean fastMoving = true;
	        boolean discontinued = false;
	        boolean reorder = (stock < 10 || fastMoving) && !discontinued;
	        stock += reorder ? 20 : 0;
	        System.out.println("Q7 Stock: " + stock);


	}

}
