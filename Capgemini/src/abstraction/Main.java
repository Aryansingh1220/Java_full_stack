package abstraction;

abstract class AbBasicCalci{
	abstract int add(int a, int b);
	abstract int sub(int a,int b);
	abstract int mul(int a , int b);
}

abstract class AbCalci1 extends AbBasicCalci{
	abstract double power(double a , double d);
}

abstract class AbCalci2 extends AbBasicCalci{
	abstract int square(double a);
}

class Calci1 extends AbCalci1{
	int add(int a, int b) {
		
		return a+b;
	}
	
	int sub(int a, int b) {
		return a-b;
		
	}
	int mul(int a , int b) {
		return a*b;
	}
	double power(double a, double b) {
		return Math.pow(a, b);
	}
}

class Calci2 extends AbCalci2{
	int add(int a, int b) {
		
		return a+b;
	}
	
	int sub(int a, int b) {
		return a-b;
		
	}
	int mul(int a , int b) {
		return a*b;
	}
	int square(double a) {
		return	(int) Math.pow(a,2);
	}
}

class BasicCalci extends AbBasicCalci{
	int add(int a, int b) {
		
		return a+b;
	}
	
	int sub(int a, int b) {
		return a-b;
		
	}
	int mul(int a , int b) {
		return a*b;
	}
}

public class Main{
	public static void main(String[] args) {
			
		AbBasicCalci a1 = new BasicCalci();
		System.out.println(a1.add(10,5));
		
		AbCalci1 a2 = new Calci1();
		System.out.println(a2.power(10, 2));
	}
}