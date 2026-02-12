package object;

public class StringMutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="hii";
		String s2="bye";
		String s3=s2;
		System.out.println(s2==s3);
		s3="hello";
		System.out.println(s2==s3);
		

	}

}
