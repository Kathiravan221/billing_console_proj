package consoleproject;

public class product {
	int id;
	String name;
	double price;
	int qty;
	
	
	public product(int id, String name, double price, int qty) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.qty = qty;
	}
	
	public void display() {
		System.out.println("-----------------------------------------");
		System.out.println("ID="+id);
		System.out.println("Name="+name);
		System.out.println("Price="+price);
		System.out.println("quantity="+qty);
	}
	
	

}
