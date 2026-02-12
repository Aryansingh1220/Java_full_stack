package functionalProgramming;

public class Demo {

	public static void main(String[] args) {
				// TODO Auto-generated method stub
//				Calci c = () -> System.out.println("Hello Lambdaaa....!");
//				c.add();
				
//				Calci c = () -> "Hello....!";
//				System.out.println(c.demo());
		
//		Calci c = (a) -> System.out.println(a);
////		System.out.println(c.demo());
//		c.test(4);
		
//		Calci c = (x) -> (x*x+88)%10;
//		System.out.println(c.test1(6));
		
//		Calci c=(a,b)->System.out.println(a+b);
//		c.test3(10, 11);
		
		Calci c=(a,b)->a-b;
		System.out.println(c.test4(10, 20));
		
		
	}

}
interface Calci{
//			void add();
//			String demo();
//			void test(int a);
//	int test1(int a);
	
//	void test3(int a,int b);
	int test4(int a,int b);

}


