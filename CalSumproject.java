/* Tiffany Redd
 * CMPSCI 2261-002
 * Project 1
 * This project will demonstrate how to call a method and return the sum of a number series.
 * The project will also demonstrate how to find all twin prime numbers using a boolean method. */

import java.util.Scanner;
import java.util.InputMismatchException;

// Methods to sum calculations based on user input.
class Sum {
	public double leftTOright(int k) {
		double LnR = 0.0;

		for(int i=1; i <= k; i++)
		{
			LnR += 1./i;
		}
		return LnR;
	}
	public double rightTOleft(int k) {
		double RnL = 0.0;

		for(int i=k; i >= 1; i--)
		{
			RnL += 1./i;
		}
		return RnL;
	}
}
// Calculations to find Twin Prime numbers. 
class Prime {
	public static boolean Calprime (long p)	{
		 if (p < 2) return false;
		 for(int t = 2; t <= p/2; t++) 
		 {
			 if (p % t == 0) return false;
		 }
		 return true;
	}
}

// Main method
public class CalSumproject {
	static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.print("Please enter a number: ");
		int n = userinput();
	    
		Sum callsum = new Sum();

		double left = callsum.leftTOright(n);
		double right = callsum.rightTOleft(n);
		System.out.println("Left to Right is: " + left);
		System.out.println("Right to Left is: " + right);

		for(int j=2; j <= 1000; j++)
		{
			if(Prime.Calprime(j) && Prime.Calprime(j+2))
			{
				System.out.printf("(%d,%d)\n", j, j+2);
			}
		}
	}

	public static int userinput() { // checking if user input is a numerical digit. 
		while (true)	
		{
			try
			{
				return scan.nextInt();
			}
			catch (InputMismatchException e)
			{
				scan.next();
				System.out.print("That's not a number. Please try again: ");
			}
			scan.close(); // close scanner.
		}  
	}
}