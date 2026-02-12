package functionalProgramming;
import java.util.*;
public class Example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Map<Integer,String> map=new HashMap();
//		map.put(101, "Aryan");
//		map.put(103, "shanu");
//		map.put(102, "Ayush");
//		map.forEach((k,v)->System.out.println(k+" "+v));
//		Map<Integer,String>m=new HashMap();
		
//		List<Integer>list=new ArrayList(Arrays.asList(1,3425,34,4543,5,8,567,566));
//		list.add(99);
//		System.out.println(list);
		
//		list.removeIf(x->x%2==0);
//		System.out.println(list);
		
//		list.replaceAll(x->x*3);
//		System.out.println(list);

		
		
		List<String>str=new ArrayList(Arrays.asList("abccc","a","cddd","dgrae","eqffasg","feaee"));
		System.out.println(str);
//		str.replaceAll(x->x.toUpperCase());
//		System.out.println(str);
//		str.replaceAll(x->x.length()>4 ? x.substring(0,3):x);
//		System.out.println(str);
		str.replaceAll(x -> x.replace("a", "*"));
		System.out.println(str);
	}

}
