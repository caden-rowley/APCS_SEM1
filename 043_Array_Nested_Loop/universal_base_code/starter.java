/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter length and width: ");
		int x = sc.nextInt();
		int y = sc.nextInt();
		System.out.print("Enter character: ");
		sc.nextLine();
		String z = sc.nextLine();
		for(int i=0;i<x;i++){
			System.out.println();
			for(int j =0;j<y;j++){
				System.out.print(z+" ");
			}
			
			
		}


		
	}
}
