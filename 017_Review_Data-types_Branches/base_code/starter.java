/*
 *	Author:  Caden Rowley
 *  Date: 9/26/25
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Character name: ");
	String name = sc.nextLine();
		
	String warrior = "warrior";
	String wizard = "wizard";
	String rogue =  "rogue";
	
	System.out.println("Would you like to be a Warrior, Wizard or Rogue? ");
	String characterclass = sc.nextLine();
		
	if (!characterclass.equalsIgnoreCase(warrior) && characterclass.equalsIgnoreCase(wizard) && characterclass.equalsIgnoreCase(rogue)){
	System.out.println("Not a class");
	}
	else {
	
	System.out.println("You have 20 points to spend.");
    System.out.println("Maximum of 10 per trait.\n");
	
    int totalPoints = 20;
    int strength = 0;
    int dexterity = 0;
    int intelligence = 0;
    int charisma = 0;
    
    System.out.print("Strength: ");
    strength = sc.nextInt();
    if (strength < 0) strength = 0;
    if (strength > 10) strength = 10;
    if (strength > totalPoints) strength = totalPoints;
    totalPoints -= strength;
    System.out.println("Points: " + totalPoints);

    System.out.print("Dexterity: ");
    dexterity = sc.nextInt();
    if (dexterity < 0) dexterity = 0;
    if (dexterity > 10) dexterity = 10;
    if (dexterity > totalPoints) dexterity = totalPoints;
    totalPoints -= dexterity;
    System.out.println("Points: " + totalPoints);

    System.out.print("Intelligence: ");
    intelligence = sc.nextInt();
    if (intelligence < 0) intelligence = 0;
    if (intelligence > 10) intelligence = 10;
    if (intelligence > totalPoints) intelligence = totalPoints;
    totalPoints -= intelligence;
    System.out.println("Points: " + totalPoints);

    System.out.print("Charisma: ");
    charisma = sc.nextInt();
    if (charisma < 0) charisma = 0;
    if (charisma > 10) charisma = 10;
    if (charisma > totalPoints) charisma = totalPoints;
    totalPoints -= charisma;
    System.out.println("Points: " + totalPoints);
    
    System.out.println("\nFinal Stats:");
    System.out.println("Name: " + name);
    System.out.println("Class:" + characterclass);
    System.out.println("Str: " + strength);
    System.out.println("Dex: " + dexterity);
    System.out.println("Int: " + intelligence);
    System.out.println("Cha: " + charisma);
}
}
}
