/*
 *	Author:  caden rowley
 *  Date: 11/13/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Phrase: ");
		String originalPhrase = sc.nextLine();
		System.out.println(originalPhrase);
		String phrase = originalPhrase;
		String reversedPhrase = "";
		int x;
		for(int i=0;phrase.indexOf(" ") != -1;i++){
			reversedPhrase = phrase.substring(0, phrase.indexOf(" ")) + " " + reversedPhrase;
            phrase = phrase.substring(phrase.indexOf(" ") + 1);
		}
		reversedPhrase = phrase + " " + reversedPhrase;

        System.out.println(reversedPhrase);

		
	}
}
