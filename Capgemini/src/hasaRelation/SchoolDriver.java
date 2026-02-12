package hasaRelation;

public class SchoolDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		School p=new School();
		p.setName("LPU");
		p.getPrinciple().setName("Aryan");
		System.out.println("School name: "+p.getName());
		System.out.println("Principle name: "+p.getPrinciple().getName());
		
	}

}
