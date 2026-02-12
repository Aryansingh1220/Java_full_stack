package looping;
import java.util.*;

public class Prog8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String pin="abc";
		Scanner sc=new Scanner (System.in);
		String str=sc.nextLine();
		boolean flag=false;
		int n=1;
		while(flag!=true) {
			if(pin.equals(str)) {
				flag=true;
				System.out.println("All set you are login!");
			}else {
				System.out.println("Login fail attempt : "+n);
				str=sc.nextLine();
				n++;
			}
			if(n==100) {
				break;
			}
		}
	}

}
