/*
 *	Author:  caden Rowley
 *  Date: 11/12/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Full Name: ");
		String fullName = sc.nextLine();
		int x = fullName.indexOf(" ") + 1;
		int y = fullName.length();
		String lastName = fullName.substring(x,y);
		System.out.println(lastName);


		
	}
}
