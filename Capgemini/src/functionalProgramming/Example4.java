package functionalProgramming;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
public class Example4 {
	String name;
	//static method to perform square(int a)
	public static void square(int a) {
	System.out.println(a*a+ " ");
	}
	
	// non -static method accepting String
	void display(int s) {
		System.out.println(s);
	}
	
	//constructor with no arg
	Example4(){
		System.out.println("Hello ....!");
	}
	
	//constructor with argument to intialize name
	Example4(int n){
		System.out.println(n);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = new ArrayList(Arrays.asList(12,24,36));
//		list.forEach(x->square(x));
		//static method using method reference
		list.forEach(Example4::square);

		//create object
		Example4 e = new Example4();
		list.forEach(e::display);
		
		
	}

}