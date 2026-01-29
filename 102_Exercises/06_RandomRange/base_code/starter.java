/*
 *	Author:Caden
 *  Date:9/16/25
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter starting number: ");
        int start = input.nextInt();
        System.out.print("Enter ending number: ");
        int end = input.nextInt();
        while (start<end) {
            int randomNum = (int)(Math.random() * (end - start)) + start;
            int randomNum1 = (int)(Math.random() * (end - start)) + start;
            int randomNum2 = (int)(Math.random() * (end - start)) + start;
            int randomNum3 = (int)(Math.random() * (end - start)) + start;
            int randomNum4 = (int)(Math.random() * (end - start)) + start;
        	System.out.println("5 Random numbers between " + start + " and " + end + ": " + randomNum + ", " + randomNum1 + ", " + randomNum2 + ", " + randomNum3 + ", " + randomNum4);
            break;
        }
        
        
	}
}
