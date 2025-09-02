package keerthana;


public class product {
String prodName;
double price;
String GST;
String discount;
String quantity;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
product p1=new product();
p1.prodName="Chocolate";
p1.price=100.00;
p1.GST="10%";
p1.discount="5%";
p1.quantity="50 gms";
System.out.println("Product Name: "+p1.prodName);
System.out.println("Product price: "+p1.price);
System.out.println("GST: "+p1.GST);
System.out.println("Discount: "+p1.discount);
System.out.println("Quantity: "+p1.quantity);
	}

}