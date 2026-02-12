package Operators;

public class task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 boolean disabled = false;
	        int att = 55;
	        boolean approved = true;
	        int examTime = 120;
	        boolean extraTime = disabled || (att < 60 && approved);
	        examTime += extraTime ? 30 : 0;
	        System.out.println("Q5 Exam Time: " + examTime);


	}

}
