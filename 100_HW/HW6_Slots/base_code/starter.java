/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
        int money = 100;
        while (money > 0) {
            System.out.println("Money: $" + money);
            System.out.print("Wager: ");
            int wager = input.nextInt();
            if (wager > money || wager <= 0) {
                System.out.println("Invalid");
            }
            else {
                int a = (int)(Math.random()*10);
                int b = (int)(Math.random()*10);
                int c = (int)(Math.random()*10);
                System.out.println(a + " " + b + " " + c);
                if (a == b && b == c) {
                    System.out.println("Jackpot +" + wager*3);
                    money += wager*3;
                }
                else if (a == b || a == c || b == c) {
                    System.out.println("Win +" + wager*2);
                    money += wager*2;
                }
                else {
                    System.out.println("Lose -" + wager);
                    money -= wager;
                }
            }
            if (money <= 0) break;
            System.out.print("Play again? ");
            String ans = input.next();
            if (ans.equalsIgnoreCase("n") || ans.equalsIgnoreCase("no")) break;
        }
        System.out.println("Done $" + money);
		
	}
}
