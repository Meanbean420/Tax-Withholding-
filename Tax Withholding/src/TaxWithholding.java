//Mariah Castorena
//Colorado State University Global Campus
//CSC320 Programming 1
//Dr. Brandes 
//December 6, 2026

	import java.util.Scanner;

	public class TaxWithholding { 
		public static void main(String[] args) {
			Scanner input = new Scanner(System.in);
		
		
			System.out.print("Enter income: ");
			double income = input.nextDouble();
		
			// 'double' is the variable type and 'income' is the name of the variable
			// The Scanner object 'input' reads what the user types and converts it to a 'double'
			// The returned value is assigned to the variable "income"
		
			if (income >= 2500) {
				double withholding = income * 0.3;
				System.out.println("Tax Withholding: $" + withholding);
				
				// The 'if' checks the condition (income >= 2500) 
				// if the condition is true, it runs the block of code that follows
				// income * 0.3 calculates the tax withholding 
				// The result is printed
				
			} else if (income >= 1500) {
				double withholding = income * 0.2; 
				System.out.println("Tax Withholding: $" + withholding); 
				
				// if the previous condition is false the program checks the next condition
				
			} else if (income >=500) {
				double withholding = income * 0.15;
				System.out.println("Tax Withholding: $" + withholding);
				
				// if the previous conditions are false the program checks the next condition
				
			} else if (income < 500) {
				double withholding = income * 0.1;
				System.out.println("Tax Withholding: $" + withholding);	
				// if every condition above is false, it catches whatever is left
			}
			
			input.close();
		}
}
	  