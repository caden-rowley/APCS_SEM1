/*
 *	Author:  CAdem
 *  Date: 10/22/25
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
		accountNumber = 0;
		balance = 0;
		isActive = false;
	}
	public BankAccount(String o){
		Owner = o;
		accountNumber = nextAccountNumber;
		balance = 0;
		isActive = true;
	}
	public BankAccount(String o, double deposit){
		Owner = o;
		accountNumber = nextAccountNumber;
		balance = deposit;
		isActive = true;
	}
	
}