/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String original = sc.nextLine();
		String x="";
		int letterCount = 0;

		for(int i=0;i<original.length();i++){
			String currentLetter = original.substring(i, i+1);
			
			
			if(currentLetter.equals(" ")){
        		x += currentLetter;
        		letterCount = 0;
    		}
    		else if(letterCount % 2 == 0){
        		x += currentLetter.toLowerCase();
    		    letterCount++;
    		}
    		else{
        		x += currentLetter.toUpperCase();
    		    letterCount++;
    		}

		}
		System.out.println(x);
	}
}
