package Operators;

public class task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int speed = 90;
        int limit = 60;
        boolean emergency = false;
        int fine = 0;
        boolean applyFine = (speed > limit && !emergency);
        fine += applyFine ? 1000 : 0;
        System.out.println("Q6 Fine: " + fine);


	}

}
