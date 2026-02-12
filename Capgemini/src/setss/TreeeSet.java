package setss;
import java.util.*;
public class TreeeSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<briyani> set=new TreeSet();
		set.add(new briyani(101,"100",3));
		set.add(new briyani(103,"100",8));
		set.add(new briyani(102,"99",6));
		System.out.println("Before sorting***************");
		System.out.println(set);
//		List<briyani>list=new ArrayList(set);
//		Collections.sort(list);
		TreeSet<Integer> s1=new TreeSet();
		s1.add(100);
		s1.add(10);
		s1.add(1);
		System.out.println(s1);
	}

}
 class briyani implements Comparable<briyani>{
	int id;
	String price;
	int quantity;
	briyani(int id,String price,int quantity){
		this.id=id;
		this.price=price;
		this.quantity=quantity;
	}
//	@override
	public int compareTo(briyani b1) {
		if(this.price==b1.price) {
			return this.quantity-b1.quantity;
		}
		return this.price.compareTo(b1.price);
	}
	public String toString() {
		return id+" "+price+" "+quantity;
	}
//	@Override
//	public int compareTo(briyani o) {
//		// TODO Auto-generated method stub
//		return 0;
//	}
	
}