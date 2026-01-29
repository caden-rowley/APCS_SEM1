/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		
		int o = 0;
		String name1 = randName();
		for (int i = 0;i<7; i++){
			String name = randName();
			int age = (int)(Math.random()*100);
			PooleDwarf x = new PooleDwarf(name, age);
			boolean y = x.isSameName(name1);
			if(y){
				o++;
			}
		}
		System.out.println(name1 + " is the name that had " + o + " matches");
		
	}
}
