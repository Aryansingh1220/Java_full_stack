package collection;
import java.util.ArrayList;
public class Example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList a1=new ArrayList();
		a1.add(10);
		a1.add(2.33);
		a1.add('k');
		a1.add("HII");
		a1.add(new Student(101,"Aryan"));
		Student s=new Student(101,"Ayush");
		a1.add(s);
		System.out.println(a1);
				
	}

}
class Student {
	int sid;
	String name;
	Student(int sid,String name){
		this.sid=sid;
		this.name=name;
		
	}
	
}
