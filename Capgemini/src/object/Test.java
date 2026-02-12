package object;
import java.util.*;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="Aryan";
		String b="Singh";
		System.out.println(a.concat(b));
		System.out.println(a.length());
		System.out.println(a.charAt(0));
		System.out.println(a.compareTo(b));
		System.out.println(a.equals(b));
		System.out.println(a.startsWith("A"));
		System.out.println(a.endsWith("an"));
		System.out.println(a.toUpperCase());
		System.out.println(a.toLowerCase());
		System.out.println(a.trim());
		String[] arr = a.split("y");
        System.out.println(Arrays.toString(arr));
		System.out.println(a.replace('A','X'));
		
	}

}
