package inheritance_2;

public class Driver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Person p=new Student("Aryan","Bijnor",101,"Student");
		Student e=new Student("Aryan","Bijnor",101,"Student");
		Person p=e;//upcasting
		Student e1=(Student)p;//downcasting
		System.out.println(e1.name);
		System.out.println(e1.address);
		System.out.println(e1.eid);
		System.out.println(e1.role);
		
		
		

	}

}
