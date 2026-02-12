package collection;
import java.util.*;
public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		ArrayList<Integer> arr = new ArrayList<>();
//		arr.add(12);
//		arr.add(24);
//		arr.add(36);
//		
//		for(Integer i : arr) {
//			System.out.println(i);
//		}
//		System.out.println(arr);
//		
//		ArrayList<String> arr1 = new ArrayList<>();
//		arr1.add("Blue");
//		arr1.add("Black");
//		arr1.add("Green");
//		arr1.add("Red");
//		
//		for(String j : arr1) {
//			System.out.println(j);
//		}
//		System.out.println(arr1);
		
		ArrayList arr2 = new ArrayList();
		arr2.add(10);
		arr2.add("Hii");
		arr2.add(true);
		arr2.add(2.0);
//		for(Object k:arr2) {
//			System.out.println(k);
//		}
		
		
//		Iterator i=arr2.iterator();
		ListIterator i=arr2.listIterator(arr2.size());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		System.out.println(i.next());
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
		while(i.hasPrevious()) {
			System.out.println(i.previous());
		}
		
		ListIterator i1=arr2.listIterator(2);
		while(i1.hasPrevious()) {
			System.out.println(i1.previous());
		}
		
		
	}

}
