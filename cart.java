package consoleproject;

public class cart {
String name;
int qty;
double price;

public cart( String name, int qty, double price) {
	this.name = name;
	this.price = price;
	this.qty = qty;
}

public double total() {
	return qty*price;
}
}
