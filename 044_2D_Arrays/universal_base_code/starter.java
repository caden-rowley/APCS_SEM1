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
		int sum1 = 0;
		double avg;
		int [][] z = new int[x][y];
		for(int i =0;i<z.length;i++){
			for(int j =0;j<z[0].length;j++){
				z[i][j] = (int)(Math.random()*100);
				sum1 = sum1 + z[i][j];
				
			}
		}
		avg = sum1/(x*y);
		System.out.println(avg);
		
	}
}
