package Operators;

public class prog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int s1=70;
		int s2=80;
		int s3=39;
		int sum=s1+s2+s3;
		String pass=((s1>=40)&& (s2>=40)&&(s3>=40))? "Pass" : "Fail" ;
		System.out.println(pass+ " : "+sum);

	}

}
