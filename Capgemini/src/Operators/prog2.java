package Operators;

public class prog2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int cart=4000;
		boolean member=true;
		String eligible=(cart>3000 && member==true)?"Yes":"No";
		int discount=(20*cart)/100;
		System.out.println(eligible + " "+discount);
	}

}
