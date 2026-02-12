package collection;
import java.util.*;
public class Student1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Student2>list=new ArrayList();
		list.add(new Student2(101,"Virat"));
		list.add(new Student2(102,"Smith"));
		list.add(new Student2(103,"Root"));
		list.add(new Student2(104,"Kane"));
//		System.out.println(list.contains(new Student2(101,"Virat")));
		System.out.println("Search Player:   ");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		boolean found=false;
		ListIterator<Student2> i=list.listIterator();
//		for (Student2 s : list) {
//		    if (s.getId() == n) {
//		        System.out.println(s.getname());
//		        found = true;
//		        break;
//		    }
//		}
		while(i.hasNext()){
			Student2 s=i.next();
		    if (s.getId() == n) {
		        System.out.println(s.getname());
		        found = true;
		        break;
		    }
		}

		if (!found) {
		    System.out.println("Not Found");
		}
//		System.out.println("************************");
//		ArrayList a1=new ArrayList();
//		a1.add(10);
//		a1.add(3.3);
//		a1.add('c');
//		a1.add(99);
//		a1.add(99);
//		System.out.println(a1.contains(99));
//		System.out.println(a1.indexOf(99));
//		System.out.println(a1.lastIndexOf(99));
//		System.out.println(a1.get(1));
		
	}

}
class Student2{
	int sid;
	String name;
	Student2(int sid,String name){
		this.sid=sid;
		this.name=name;
	}
	int getId() {
		return sid;
	}
	String getname() {
		return name;
	}
	
}
