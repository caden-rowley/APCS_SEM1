/*
 *	Author:  caden
 *  Date: 10/14/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		System.out.print(power(6, 3));



		
	}
	public static int power(int x, int y){
		int a = 1;
		int b = x;
		while(a != y){
			x *= b;
			a++;
		}
		return x;
	}
}
