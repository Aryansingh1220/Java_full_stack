package oops;
public class Price {
	private int price;
	public void setPrice(int price) {
		if(price>0) {
			this.price=price;
		}
	}
	public int getPrice() {
		return price;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Price a=new Price();
		System.out.println(a.price);
		a.setPrice(120);
		System.out.println(a.getPrice());
	}  
}
