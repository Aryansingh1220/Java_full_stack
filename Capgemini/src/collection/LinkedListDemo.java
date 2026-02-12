package collection;
import java.util.*;
public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		LinkedList<Integer> list =new LinkedList();
//		list.add(10);
//		list.add(99);
//		list.add(69);
//		list.add(88);
//		System.out.println(list);
//		System.out.println(list.size());
		
		
		
		LinkedList list =new LinkedList();
		list.add(10);
		list.add(99.4);
		list.add('c');
		list.add("Aryan");
		System.out.println(list);
		System.out.println(list.size());
		
		list.remove(2);
		System.out.println(list.contains(10));
		System.out.println(list);
		System.out.println(list.size());
		

	}

}
