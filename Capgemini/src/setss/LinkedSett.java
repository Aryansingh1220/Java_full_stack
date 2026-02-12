package setss;
import java.util.*;
public class LinkedSett {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet set=new LinkedHashSet();
		set.add(new Teacher(101,"abc","math"));
		set.add(new Teacher(102,"xyz","english"));
		set.add(new Teacher(103,"pqr","science"));
		System.out.println("Before Sorting........");
		System.out.println(set);
		
		
		
		List<Teacher> list = new ArrayList<>(set);

        // Sort list
        Collections.sort(list);
//		Collections.sort(set);
		System.out.println("After Sorting........");
		System.out.println(list);
		
		

	}

}
class Teacher implements Comparable<Teacher>{
	int id;
	String name;
	String sub;
	Teacher(int id,String name,String sub){
		this.id=id;
		this.name=name;
		this.sub=sub;
		
	}
	public String toString() {
		return id+" "+name+" "+sub;
	}
//	@Override
	public int compare(Teacher t1,Teacher t2) {
		return t1.id - t2.id; 
	}
//	@Override
	public int compareTo(Teacher t1) {
		// TODO Auto-generated method stub
		return this.name.compareTo(t1.name);
	}
//	@Override
//	public int compareTo(Teacher o) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
}
