/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.print("Farenheit: ");
		double fahrenheit = input.nextDouble();
		double celsius = (fahrenheit-32)*(5.0/9.0);
		System.out.print("The temp in celcius is " + celsius);
	}
}
