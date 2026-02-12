package object;

public class Student {
	int sid;
	String name;
	Student(int sid,String name){
		this.sid=sid;
		this.name=name;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student(101,"Aryan");
		Student s1=new Student(101,"Aryan");
		Student s2=new Student(101,"Aryann");
//		System.out.println(s.getClass());
		System.out.println(s.toString());
		System.out.println(s.equals(s1));
		System.out.println(s.equals(s2));
		System.out.println(s.hashCode());
		System.out.println(s1.hashCode());
		System.out.println(s.hashCode()==s1.hashCode());
 
	}
//	@Override
	public String toString() {
		return sid+" , "+name;
	}
	
	//override equals
	public boolean equals(Object o) {
		Student s=(Student)o;
		return this.sid==s.sid && this.name==s.name; 
	}
	
	//override hashCode
	public int hashCode() {
		return sid+name.hashCode();
	}
}
