package oops;

public class Customer {
	int c_id;
	String name;
	String address;
//constructor initialize cid
	Customer(int c_id){
		this.c_id = c_id;
	}
//constructor to initialize c_id name
	Customer(int  c_id,String name){
		this.c_id = c_id;
		this.name = name;
	}
//constructor to initialize c_id,name,address
	Customer(int c_id,String name,String address){
		this.c_id = c_id;
	this.name = name;
		this.address = address;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer c1 = new Customer(101);
		Customer c2 = new Customer(102," Aryan");
		Customer c3 = new Customer(103," Aryan"," Bijnor");
		System.out.println(c1.c_id);
		System.out.println(c2.c_id + c2.name);
		System.out.println(c3.c_id + c3.name + c3.address);

	}

}