package Assign2;

public class EmployeeSalary {
	String name = "shanish";
	double salary;
	double total;
	
	double CalculateSalary(double basic, double allowance) 
	{
		double gross= basic + allowance;
		return gross;
	}
	
	double CalculateNetSalary(double salary, double deduction)
	{
		double net = salary - deduction;
		return net;
	}
	
	void DisplayDetails()
	{
		System.out.println(name);
		System.out.println(salary);
		System.out.println(total);
	}
	
	public static void main(String[] args) {
		EmployeeSalary obj1 = new EmployeeSalary();
		obj1.salary = obj1.CalculateSalary(25000,5000);
		
		
		obj1.total = obj1.CalculateNetSalary(obj1.salary,2000);
		
		obj1.DisplayDetails();
	}
	

}
