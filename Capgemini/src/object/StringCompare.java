package object;

public class StringCompare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="abc";
		String b="Abc";
		String c="ABC";
		System.out.println(a==b);
		System.out.println(a.equals(b));
		System.out.println(a.compareTo(b));
		System.out.println(a.compareToIgnoreCase(c));

	}

}
