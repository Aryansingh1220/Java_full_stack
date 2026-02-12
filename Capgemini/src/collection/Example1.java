package collection;
import java.util.*;

public class Example1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList a1=new ArrayList();
		a1.add(1);
		a1.add(10.1);
		a1.add('c');
		a1.add("Aryan");
		a1.add(true);
		System.out.println(a1);
		
		ArrayList a2=new ArrayList();
		a2.addAll(a1);
		a2.add(999);
		a2.add(3,8.69);
		System.out.println(a2);
		
		
		a2.remove(4);
		System.out.println(a2);
		a2.removeAll(a2);
		System.out.println(a2);
		
				

	}

}
