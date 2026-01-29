/*
 *	Author: Caden 
 *  Date: 8/27/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int first = sc.nextInt();
		int second = sc.nextInt();
		if (first == second){
			System.out.println("They are the same");
		}
		if (first != second){
			System.out.println("They are different");
		}
	}
}
