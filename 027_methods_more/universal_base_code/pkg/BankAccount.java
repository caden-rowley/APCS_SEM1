/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount{
	private String Owner;
	private int accountNumber;
	private double balance;
	private boolean isActive;
	private static int nextAccountNumber = generateStartingValue() + 1;
	
	private static int generateStartingValue(){
		return (int)(Math.random()*(1000-50+1))+50;
	}
	public BankAccount(){
		Owner = "unknown";
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		balance = 0;
		isActive = false;
	}
	public BankAccount(String o){
		Owner = o;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		balance = 0;
		isActive = true;
	}
	public BankAccount(String o, double deposit){
		Owner = o;
		accountNumber = nextAccountNumber;
		nextAccountNumber++;
		balance = deposit;
		isActive = true;
		
	}
	public void checkBalance(){
		System.out.println("balance:" + balance);
	}
	public void displayAccountInfo(){
		System.out.println("Owner:" + Owner);
		System.out.println("accountNumber:" + accountNumber);
		System.out.println("balance: " + balance);
		System.out.println("The account is active: " + isActive);
	}
	
}

