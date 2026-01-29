/*
 *	Author:caden
 *  Date:9/29/25
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Animal, object or, face");
		String x = sc.nextLine();
		if (x.equalsIgnoreCase("animal")){
			System.out.println("|\\---/|");
			System.out.println("| o_o |");
			System.out.println(" \\_^_/");
		}
		if (x.equalsIgnoreCase("object")){
			System.out.println("  _  _");
			System.out.println(" | || | _");
			System.out.println("-| || || |");
			System.out.println("- | || || |-");
			System.out.println("-  \\_  || |");
			System.out.println("    |  _/");
			System.out.println("   -| | \\");
			System.out.println("    |_|-");
		}
		if (x.equalsIgnoreCase("face")){
			System.out.println(" ______ ");
			System.out.println("/ _  _ \\");
			System.out.println("| @  @  |");
			System.out.println("|   ^   |");
			System.out.println("\\   =   /");
			System.out.println(" \\_____/");
			System.out.println("");
			System.out.println("");
		}
	}
}
