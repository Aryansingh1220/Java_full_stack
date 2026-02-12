package functionalProgramming;

import java.util.Arrays;
import java.util.*;
public class Streamss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//array dont have stream
//		int[] arr= {10,20,304,50,60};
//		Arrays.stream(arr).filter(x->x%2==1).forEach(System.out::println);
		
		List<Integer>list=Arrays.asList(11,20,37,40,9);
		list.stream().map(x->(x%2==1)  ?x*x :0 ).forEach(System.out::println);

	}

}
