/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		int first = (int)(Math.random()*(80 - 30) + 30);
		int second = (int)(Math.random()*(140 - 90) + 90);

		System.out.println((int)(Math.random()*20 + 15));
		System.out.println((int)(Math.random()*(15235 - 5234) + 5234));
		System.out.println((int)(Math.random()*(second - first ) + first));
	}
}
