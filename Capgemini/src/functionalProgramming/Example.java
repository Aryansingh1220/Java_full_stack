package functionalProgramming;
import java.util.*;
public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>list=Arrays.asList(10,20,5,3,6767,34,30,40,50,60);
//		for(Integer i:list) {
//			System.out.println(i);
//		}
		//iterate using lambda
//		list.forEach(n->System.out.println(n));
//		Collections.sort(list,(a,b)->a.compareTo(b));
		Collections.sort(list,(a,b)->a-b);
		System.out.println(list);
		Collections.sort(list,(a,b)->b-a);
		System.out.println(list);
//		list.remove(3);
//		list.add(10);
//		System.out.println(list);
		
	}

}
