package inheritance_2;

public class Student extends Person{
	int eid;
	String role;
	Student(String name,String address,int eid,String role){
		super(name,address);
		this.eid=eid;
		this.role=role;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
