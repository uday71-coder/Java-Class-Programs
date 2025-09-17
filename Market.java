class Product {
	private String productName;
	private int productCode, quantity;
	private double price;

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getProductCode() {
		return productCode;
	}

	public void setProductCode(int productCode) {
		this.productCode = productCode;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [productName=" + productName + ", productCode=" + productCode + ", quantity=" + quantity
				+ ", price=" + price + "]";
	}
	

	

	

}

public class Market {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i,totalProducts=0;
		double totalAmount=0;
		Product p[]=new Product[3];
		for(i=0;i<p.length;i++) {
			p[i]=new Product();
		}
		p[0].setProductCode(01);
		p[0].setProductName("Fogg Perfume");
		p[0].setQuantity(1);
		p[0].setPrice(150.00);
		
		p[1].setProductCode(21);
		p[1].setProductName("Soap");
		p[1].setQuantity(5);
		p[1].setPrice(250.00);
		
		p[2].setProductCode(24);
		p[2].setProductName("Rice Bag");
		p[2].setQuantity(1);
		p[2].setPrice(1200.00);
		
		for(i=0;i<p.length;i++) {
			totalProducts+=p[i].getQuantity();
			totalAmount+=p[i].getPrice();
		}
		
		System.out.println("Bill");
		System.out.println("-".repeat(70));
		System.out.println("Product Code  Product Name    Quantity       Price");
		System.out.println("-".repeat(70));
		for(i=0;i<p.length;i++) {
			System.out.println(p[i]);
			//System.out.println(p[i].getProductCode() + "       " + p[i].getProductName() + "        "+p[i].getQuantity() +"      "+p[i].getPrice());
		}
		System.out.println("-".repeat(70));
		System.out.println("Total Products = "+totalProducts+"  Total Amount = "+totalAmount);
		

	}

}
