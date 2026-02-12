package threadd;
import java.util.*;
public class Example1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Test t1=new Test();
		Test t2=new Test();
		Thread t=new Thread(t1);
		Thread tt=new Thread(t2);
//		t.run();
//		tt.run();

//		t.start();
//		tt.start();
		
		t.start();
		//t.join();
		tt.start();
		
		t.sleep(1500);
//		t.join();
		System.out.println("From main");
		
		
	}

}
class Test implements Runnable{
	public void run() {
//		System.out.println("Thread is running");
//		System.out.println(Thread.currentThread().getName());
		
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
}
