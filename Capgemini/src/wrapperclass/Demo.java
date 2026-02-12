package wrapperclass;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		Integer k=Integer.valueOf(n);//boxing
		//Integer k=n;//boxing
		System.out.println(k);		
		
		Integer z=100;
		int a=z.intValue();//unboxing
		System.out.println(a);

	}

}
