package setss;
import java.util.*;
public class Queuee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Queue q=new LinkedList();
//		q.add(01);
//		q.add("A");
//		q.add(10.3);
//		System.out.println(q.peek());
//		System.out.println(q.contains(01));
//		System.out.println(q.element());//top element
//		System.out.println(q.poll());
//		System.out.println(q);
		
		
		Queue q=new ArrayDeque();
//		q.remove();
		q.add(01);
		q.add("A");
		q.add(10.3);
		System.out.println(q.peek());
		System.out.println(q.contains(01));
		System.out.println(q.element());//top element
		System.out.println(q.poll());
		q.remove();
		System.out.println(q);
		

	}

}
