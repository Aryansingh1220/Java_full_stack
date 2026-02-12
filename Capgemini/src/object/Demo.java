package object;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s=new String ("Hii");
		String s1="Hii";
		System.out.println(s==s1);
		System.out.println(s.equals(s1));
		String s2=new String("Hii");
		System.out.println(s2==s1);//compares reference
		System.out.println(s1.equals(s2));//compare content

	}

}
