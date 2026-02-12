package exception;
import java.util.*;
class InvalidTemperature extends Exception{
	InvalidTemperature(String str){
		super(str);
	}
}
public class Temperature {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Temperature: ");
		int temp=sc.nextInt();
		try {
			temperature(temp);
		}
		catch(InvalidTemperature e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	public static void temperature(int temp) throws InvalidTemperature{
		if(temp>=50 && temp<=100) {
			System.out.println("Mesurable temperatue: "+temp);
		}
		else {
			throw new InvalidTemperature("Temperature is out of range"); 
		}
	}

}
