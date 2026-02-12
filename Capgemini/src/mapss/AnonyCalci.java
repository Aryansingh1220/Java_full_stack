package mapss;
import java.util.*;
interface calci{
	void add();
	void show(int a,int b);
}
public class AnonyCalci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		calci c=new calci(){
			public void add() {
				System.out.println(1+2);
			}
			public void show(int a,int b) {
				System.out.println(a+b);
			}
		};
		c.add();
		c.show(10,20);

	}

}
