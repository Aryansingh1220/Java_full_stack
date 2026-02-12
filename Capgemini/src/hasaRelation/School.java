package hasaRelation;

public class School {
	private String name;
	public School setName(String name) {
		this.name=name; 
		return this;
	}
	public String getName() {
		return name;
	}
	Principle p=new Principle();
	public Principle getPrinciple() {
		return p;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}

}
