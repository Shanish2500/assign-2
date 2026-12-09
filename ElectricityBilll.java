package Assign2;

public class ElectricityBilll {
	
	double CalculateBill(int units) {
		double bill;
		
		if(units <= 100) {
		 bill = units * 2;
		}else if (units <= 200) {
			bill = (100 * 2) + (units - 100) * 3;   //first 100 units kuh 2 per unit panniachi, balance unit kandipidika total unit leh 100 minus pandroo
		}else {
			bill = (100 * 2) + (100 * 3)+ (units - 200) * 5;
		}
		return bill;
		
	}
	double addFixedCharge(double bill) {
		double finalbill = bill + 50;
		return finalbill;
		
	}
	void display(double bill, double finalbill) {
		System.out.println("bill amount : " + bill);
		System.out.println("final charged bill amount : " + finalbill);
	}
	
	public static void main(String[] args) {
		ElectricityBilll obj = new ElectricityBilll();
		double bill = obj.CalculateBill(250);
		double finalbill = obj.addFixedCharge(bill);
		
		obj.display(bill, finalbill);
	}

}