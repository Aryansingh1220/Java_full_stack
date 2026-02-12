package decisionmaking;
import java.util.*;
public class task20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		char ch=sc.next().charAt(0);
		if(Character.isLetter(ch)) {
			System.out.println("Character");
			
		}
		else if(Character.isDigit(ch)) {
			System.out.println("Digit");
		}
		else {
			System.out.println("Special Character");
		}
	}

}
