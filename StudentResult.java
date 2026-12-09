package Assign2;

public class StudentResult {
	
	   int CalculateTotal(int mark1,int mark2,int mark3,int mark4,int mark5)
		{
			int total = mark1 + mark2 + mark3 + mark4 +  mark5;
			return total;
		}

	   double CalculateAverage(int total)
	   {
		   double average = total / 5.0;
		   return average;
	   }
	   
	   String ClaculateGrade(double average)
	   {
		   if(average >= 90) {
			   return "A";
		   }else if (average >= 75) {
			   return "B";
		   }else if (average >= 50) {
			   return "C";
		   }else {
			   return "FAIL";
		   }
	   }
	   
	   void display(int total,double average,String grade)
	   {
		   System.out.println(total);
		   System.out.println(average);
		   System.out.println(grade);
	   }
	   
	   public static void main(String[] args) {
		   StudentResult obj = new StudentResult();
		   int total = obj.CalculateTotal(90,76,89,88,95);
		   double average = obj.CalculateAverage(total);
		   String grade = obj.ClaculateGrade(average);
		   
		   obj.display(total, average, grade);
		   
		   
	   }
	}