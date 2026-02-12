package hasaRelation;


public class Car {
	private String brand;
	public void setBrand(String brand) {
		this.brand=brand;
	}
	public String getBrand(){
		return brand;
	}
	Engine e=new Engine();
	public Engine getEngine() {
		return e;
	}
	Car (String brand){
		this.brand=brand;
	}
	Car(){
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
