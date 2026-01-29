/*
 *	Author:  caden	
 *  Date: 10/6/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Name:");
		String y = sc.nextLine();
		System.out.print("Num:");
		int x =  sc.nextInt();
		int print = 0;
		while(print<x){
			System.out.println(y);
			print++;
		}



		
	}
}
