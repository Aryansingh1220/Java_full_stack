package oops;

public class StudentP {
	int sId;
	String name;
	StudentP(int sId,String name){
		this.sId=sId;
		this.name=name;	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentP s=new StudentP(101,"Aryan");
		accept(s);

	}
	public static void accept(StudentP s1) {
		System.out.println(s1.sId);
		System.out.println(s1.name);
		
		
		
	}

}
