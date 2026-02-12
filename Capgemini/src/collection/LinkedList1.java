package collection;
import java.util.*;
public class LinkedList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList l1=new LinkedList();
		l1.add(new Employee(101,"Aryan"));
		l1.add(new Employee(102,"Ayush"));
		l1.add(new Employee(103,"shannu"));
		System.out.println(l1);
		
		Scanner sc=new Scanner(System.in);
		boolean flag=false;
		int n=sc.nextInt();
		Iterator<Employee> i=l1.iterator();
		while(i.hasNext()) {
			Employee e=i.next();
			if(e.getId()==n) {
				i.remove();
				flag=true;
			}
		}
		if(flag) {
			System.out.println("Employee removed");
			System.out.println(l1);
		}
		else {
			System.out.println("Not found");
		}

	}

}
class Employee{
	int id;
	String name;
	Employee(int id,String name){
		this.id=id;
		this.name=name;
	}
	int getId() {
		return id;
	}
	String getName() {
		return name;
	}
	public String toString() {
        return id + " " + name;
    }
	
}