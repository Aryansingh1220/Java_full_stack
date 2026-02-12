package mapss;
import java.util.*;
public class HashMap1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer,String>map=new HashMap();
		map.put(1, "Aryan");
		map.put(4, "Ayush");
		map.put(2, "shannu");
		map.put(3, "Ninja");
		System.out.println(map.entrySet());
		System.out.println(map.values());
		System.out.println(map.keySet());
		System.out.println(map.containsKey(1));
		System.out.println(map.containsKey(6));
	}

}
