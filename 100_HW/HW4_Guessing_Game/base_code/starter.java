/*
 *	Author:Caden
 *  Date:9/21/25
 * 	Collaborator:
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
        int choice = (int)(Math.random()*3);
        
        String answer = "";
        String hint1 = "";
        String hint2 = "";
        
        if (choice == 0) {
            answer = "volleyball";
            hint1 = "I am a sport played with a net and a ball.";
            hint2 = "Teams try to hit the ball over the net without it touching the ground.";
        }
        else if (choice==1){
        	answer = "dog";
            hint1 = "I am often called a person's best friend.";
            hint2 = "I bark and come in many breeds.";
        }
        else {
        	answer = "earth";
        	hint1 = "I am a planet in our solar system";
        	hint2 = "I a the only one with humans on it";
        }
        
        System.out.println("Here is your first hint:");
        System.out.println(hint1);
        System.out.print("Your guess: ");
        String guess = input.nextLine();
        
        if (guess.equalsIgnoreCase(answer)) {
        	System.out.println("correct");
        }
        else {
        	System.out.println("second hint:" + hint2);
        	System.out.println("Your Guess: ");
        	guess=input.nextLine();
        }
        if (guess.equalsIgnoreCase(answer)) {
            System.out.println("Correct!");
        } else {
        	System.out.println("The answer was " + answer);
        }
	}
}
