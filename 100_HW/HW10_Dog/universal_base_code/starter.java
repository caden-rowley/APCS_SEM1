/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Dog x = new Dog("Teddy");
		x.setAge(6);
		Dog y = new Dog("Phantom", "Black lab");
		
		boolean z = x.isSleeping();
		if(z){
			String u = x.getName();
			System.out.println(u + " is sleeping");
		}
		else{
			x.bark();
		}
		boolean w = y.isSleeping();
		if(w && !z){
			y.bark();
		}
		else if (!w && !z){
			y.bark();
		}

	}
}
