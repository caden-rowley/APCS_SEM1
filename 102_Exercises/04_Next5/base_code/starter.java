/*
 *	Author: Caden
 *  Date: 9/9/25
 *	Collaborator(s): none
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner input = new Scanner(System.in);

	System.out.print("Enter an integer: ");
    int num = input.nextInt();

    System.out.println("\nThe next 5 integers are:");
    for (int i = 1; i <= 5; i++) {
        System.out.println(num + i);
    }

    System.out.println("\nThe next 5 multiples of " +num + " are:");
    for (int i = 1; i <= 5; i++) {
        System.out.println(num * i);
    }

    System.out.println("\n"+num+" divided by 100 = "+(num/100.0));
    System.out.println(num+" divided by 10 = "+(num/10.0));
    input.close();
	}
}
