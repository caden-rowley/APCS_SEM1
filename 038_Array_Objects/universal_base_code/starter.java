/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] wizardArr = new Wizard[100];
		Warrior[] warriorArr = new Warrior[100];
		for(int i=0;i<wizardArr.length;i++){
			wizardArr[i] = new Wizard();
		}
		for(int i=0;i<warriorArr.length;i++){
			warriorArr[i] = new Warrior();
		}
		
		int wizardNumber = 0;
		int warriorNumber = 0;
		for(int i=0;true;i++){
			if(wizardNumber == 100 || warriorNumber == 100){
				break;
			}
				while(!wizardArr[wizardNumber].isDead() && !warriorArr[warriorNumber].isDead()){
					wizardArr[wizardNumber].attack(warriorArr[warriorNumber]);
					warriorArr[warriorNumber].attack(wizardArr[wizardNumber]);
					
				}
				if(wizardArr[wizardNumber].isDead()){
					wizardNumber++;
				}
				if(warriorArr[warriorNumber].isDead()){
					warriorNumber++;
				}
				
				
		}
		if(wizardNumber == 100){
    		System.out.println("Warriors won with " + (warriorArr.length-warriorNumber));
    		
		} 
		else if(warriorNumber == 100){
    		System.out.println("Wizards won with "  + (wizardArr.length-wizardNumber));
		}
		}
		

	}

