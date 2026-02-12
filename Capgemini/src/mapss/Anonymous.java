package mapss;
import java.util.*;
interface Demo{
	void show();
}
public class Anonymous {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d=new Demo() {
			public void show() {
				System.out.println("This is from anonymous");
			}
		};
		
		d.show();
		

	}

}
