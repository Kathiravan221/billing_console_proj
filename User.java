package consoleproject;

import java.awt.Choice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.print.attribute.standard.JobOriginatingUserName;

public class User {
	List<product> products=new ArrayList<product>();
	List<cart> cart=new ArrayList<cart>();
	Scanner scn=new Scanner(System.in);
	
	public  void add() {
		System.out.println("----------------------------------------------");
		System.out.println("enter the id");
		int id=scn.nextInt();
		System.out.println("enter the product name");
		String name=scn.next();
		System.out.println("enter the price");
		double price=scn.nextInt();
		System.out.println("enter the quty");
		int qty=scn.nextInt();
		
		product p=new product(id, name, price, qty);
		products.add(p);
		
		System.out.println("products where added successfully");
	}
	
	public void view() {
		System.out.println("---------------------------------------------");
		if(products.isEmpty()) {
			System.out.println("no products");
		}
		else
		{
		for(product p:products)
			p.display();
		}
	}
	public void update() {
		System.out.println("--------------------------------------------");
		System.out.println("enter the id");
		int id=scn.nextInt();
		boolean found=false;
		for(product p:products) {
			if(p.id==id) {
			System.out.println("enter the price");
			p.price=scn.nextDouble();
			System.out.println("enter the quamtity");
			p.qty=scn.nextInt();
			found=true;
			System.out.println("produted was updated sucessfully");
			}
		}
		if(!found)
			System.out.println("not updated");
	}
	public void delete() {
		System.out.println("----------------------------------------------");
		System.out.println("enter id to delete the product");
		int id=scn.nextInt();
		boolean found=false;
		for(int i=0; i<products.size(); i++) {
			if(id==i) {
				products.remove(i);
				found=true;
				System.out.println("deleted successfulluy");
				break;
			}
		}
		if(!found)
			System.out.println("not deleted");
	}
	public void purchase() {
		System.out.println("------------------------------------------------");
		System.out.println("enter the id to bill");
		int id=scn.nextInt();
		boolean found=false;
		for(product p:products) {
			if(p.id==id) {
			System.out.println("enter the quanty");
			int buyqty=scn.nextInt();
			if(buyqty<=p.qty) {
			cart.add(new cart(p.name,buyqty,p.price));
			p.qty=p.qty-buyqty;
			System.out.println("product added to cart");
			}
			else {
				System.out.println("in saffcient stock");
			}
			found =true;
			break;
			}
			if(!found) {
				System.out.println("product not found");
			}
		}
	}
	public void bill() {
		if(cart.isEmpty())
			System.out.println("cart is empty");
		System.out.println("Bill");
		double grandtotal=0;
		for(cart c:cart) {
			grandtotal=c.total();
			 System.out.println(
	                    c.name + " | " +
	                    c.price + " | " +
	                    c.qty + " | Total = " + grandtotal);
			 System.out.println("----------------------------");
		        System.out.println("GRAND TOTAL : " + grandtotal);
		        System.out.println("============================");
		}
	}
	public static void main(String[] args) {
		int i;
		Scanner sc=new Scanner(System.in);
		Login l=new Login();
		User u=new User();
		
		System.out.println("enter the mail");
	    l.username=sc.nextLine();
	    System.out.println("enter the password");
	    l.password=sc.nextLine();
	    
	    String usexp="[a-z0-9]+@gmail[.]com";
	    Pattern p=Pattern.compile(usexp);
	    Matcher m=p.matcher(l.username);
	    
	    String psexp="(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9])(?=.*[0-9])..{4,12}";
	    Pattern p1=Pattern.compile(psexp);
	    Matcher m1=p1.matcher(l.password);
	    
	    if(m.matches()&&m1.matches()) {
	    	System.out.println(" Login Sucessfull");
	    	do {
	    		System.out.println("1.add product");
	    		System.out.println("2.view product");
	    		System.out.println("3.update product");
	    		System.out.println("4.delete product");
	    		System.out.println("5.purchase product");
	    		System.out.println("6.bill the products");
	    		System.out.println("7.exit");
	    		 i=sc.nextInt();
	    		switch (i) {
				case 1:
				u.add();
					break;
				case 2:
					u.view();
						break;
				case 3:
					u.update();
						break;
				case 4:
					u.delete();
						break;
				case 5:
					u.purchase();
						break;
				case 6:
					u.bill();;
						break;
				case 7:
					System.out.println("thank you");
						break;

				default:
					System.out.println(" invalid choice");
				}
	    		
	    	}while(i!=7);
	    }
	    
	    else
	    	System.err.println("Username or Passsword Incorrect");
		
	}

}
