package Operators;

public class task10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int score = 120;
	        boolean completed = true;
	        boolean cheated = false;
	        boolean bonus = (score > 100 && completed && !cheated);
	        score += bonus ? 50 : 0;
	        System.out.println("Score: " + score);


	}

}
