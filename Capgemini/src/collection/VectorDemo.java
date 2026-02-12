package collection;
import java.util.*;
public class VectorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector v1=new Vector();
		v1.add(new Customer(101,"Aryan",8077241665L));
		v1.add(new Customer(102,"abc",922982L));
		v1.add(new Customer(103,"xyz",987987987L));
		System.out.println("Enter name: ");
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		boolean flag=false;
		boolean f1=true;
		Iterator<Customer> it=v1.iterator();
		while(it.hasNext()) {
			Customer c=it.next();
			if(c.getName().equals(str)) {
				System.out.println(c.id+" "+c.name+" "+" "+c.num);
				f1=false;
				break;
			}
//			else {
//				break;
//			}
		}
		if(f1) {
			System.out.println("Not exist");
		}
		Iterator<Customer> i1=v1.iterator();
		int n=sc.nextInt();
		while(i1.hasNext()) {
			Customer cd=i1.next();
			if(cd.getId()==n) {
				i1.remove();
				flag=true;
			}
		}
		if(flag) {
			System.out.println("Employee removed");
			System.out.println(v1);
		}
		else {
			System.out.println("Not found");
		}

	}

}
class Customer{
	int id;
	String name;
	long num;
	Customer(int id,String name,long num){
		this.id=id;
		this.name=name;
		this.num=num;
	}
	int getId() {
		return id;
	}
	String getName() {
		return name;
	}
	long getNum() {
		return num;
	}
	public String toString() {
		return id+" "+name+" "+num;
	}
	
}