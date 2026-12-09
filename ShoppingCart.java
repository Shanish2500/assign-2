package Assign2;

public class ShoppingCart {

	
	int CalculateTotal(int product1, int product2, int product3)
	{
		int total = product1 + product2 + product3;
		return total;
	}
	
	double CalculateDiscount(int total,String membership) 
	{
	
		if (membership == "gold") {
			return total * (20.0/100) ;
		}else if(membership == "silver") {
			return total * (10.0/100);
		}else {
			return total * (5.0/100);
		}
	}
	
	double FinalAmount(int total, double discount) 
	{
		double discountedprice = total - discount;
		return discountedprice;
	}
	
	void display(int total, double discount, double finalamount) {
		System.out.println("total " + total);
		System.out.println("memebership discount " + discount);
		System.out.println("final discounted price " + finalamount);
	}
	
	public static void main(String[] args) {
		ShoppingCart obj = new ShoppingCart();
		
		int total = obj.CalculateTotal(2000, 50000, 3000);
		double discount = obj.CalculateDiscount(total,"gold");
		double finalamount = obj.FinalAmount(total,discount);
		
		obj.display(total, discount,finalamount);
		
		
	}

}