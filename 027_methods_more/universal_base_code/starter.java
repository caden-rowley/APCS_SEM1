/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String owner;
		double deposit;
		System.out.println("Welcome to the Atm");
			while(true){

				System.out.println(" 1. No owner\n 2. Owner but no deposit\n 3. Owner and Deposit");
				int accountChoice = sc.nextInt();
				sc.nextLine();
				if (accountChoice == 1){
					BankAccount x = new BankAccount();
				}
				if (accountChoice == 2){
					System.out.print("Owner: ");
					owner = sc.nextLine();
					
					BankAccount x = new BankAccount(owner);
				}
				if (accountChoice == 3){
					System.out.print("Owner: ");
					owner = sc.nextLine();
					System.out.print("Deposit #: ");
					deposit = sc.nextDouble();
					sc.nextDouble();
					BankAccount x = new BankAccount(owner, deposit);
				}
				System.out.println("1. Check Balance\n 2.Display Details")
			}
			
			
		
			
	}
}
		
		
		
		/*BankAccount x = new BankAccount("Caden", 150);
		BankAccount y = new BankAccount("Caden");
		BankAccount z = new BankAccount();

		x.displayAccountInfo();

		y.displayAccountInfo();

		z.displayAccountInfo();*/
		
	
	

