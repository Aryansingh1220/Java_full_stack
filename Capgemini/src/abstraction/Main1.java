package abstraction;

abstract class Car{
	private boolean isSedan;
	private int seats;
	
	Car(boolean isSedan,int seats){
		this.isSedan = isSedan;
		this.seats = seats;
	}
	
	public boolean IsSedan() {
		return isSedan;
	}
	public int getSeats() {
		return seats;
	}
	abstract public int getMilage();	
}



class Wagonr extends Car{
	Wagonr(){
		super(false, 5);
	}
	@Override
	public int getMilage() {
		return 18;
	}
}


class HondaCity extends Car{
	HondaCity(){
		super(true,5);
	}
	@Override
	public int getMilage() {
		return 25;
	}
	
}

class Innova extends Car{
	Innova(){
		super(false,7);
	}
	@Override
	public int getMilage() {
		return 22;
	}
	
}
public class Main1 {
	public static void main(String[] args) {
		Car c1 = new Wagonr();
		Car c2 = new HondaCity();
		Car c3 = new Innova();
		
		System.out.println(c1.getMilage());
		System.out.println(c2.getMilage()); 
		System.out.println(c3.getMilage());
		
		
	}

}