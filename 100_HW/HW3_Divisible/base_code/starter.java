/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		if (a%2==0) {
			System.out.println("A is even");
		}
		else {
			System.out.println("A is odd");
		}
		if (b%2==0) {
			System.out.println("b is even");
		}
		else {
			System.out.println("b is odd");
		}
		if (a%3==0 && a%4==0 && a%5==0) {
			System.out.println("a is disivible by 3 4 and 5");
		}
		else {
			System.out.println("a is not disible by 3 4 and 5");
		}
		if (b%3==0 && b%4==0 && b%5==0) {
			System.out.println("b is disivible by 3 4 and 5");
		}
		else {
			System.out.println("b is not disible by 3 4 and 5");
		}
	}
}
