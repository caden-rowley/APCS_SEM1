/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/

		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
    
        System.out.print("Word to hide: ");
		String hiddenWord = sc.nextLine();
		String [][] arr = new String[hiddenWord.length()+5][hiddenWord.length()+5];
		//int direction = (int)(Math.random()*3+1);
		int direction = 3;
		//boolean Forward = Math.random()<0.5;
		boolean Forward=true;
		
		int len = hiddenWord.length();
		int x;
		int letterIndex;
		//boolean way = Math.random()<0.5;
		boolean way = false;
		int startingLetterX = (int)(Math.random()*(arr[0].length-(len-1)));
		int startingLetterY = (int)(Math.random()*(arr.length-(len-1)));
		System.out.println(Forward + " " + direction);
		if(direction == 1){
			for(int i=0;i<len;i++){
				if(Forward){
					letterIndex = i;
				} 
				else{
					letterIndex = len-1-i;
				}
				arr[startingLetterY][startingLetterX+i] = hiddenWord.substring(letterIndex, letterIndex+1);
			}
		}
		else if(direction == 2){
			for(int i=0;i<len;i++){
				if(Forward){
					letterIndex = i;
				} 
				else{
					letterIndex = len-1-i;
				}
				arr[startingLetterY+i][startingLetterX] = hiddenWord.substring(letterIndex, letterIndex+1);
			}
		}
		
		else if(direction == 3){
			if(way){
				startingLetterX = (int)(Math.random()*(arr[0].length-(len-1)));
				startingLetterY = (int)(Math.random()*(arr.length-(len-1))+(len-1));
			}
			for(int i=0;i<len;i++){
				if(Forward){
					letterIndex = i;
				} 
				else{
					letterIndex = len-1-i;
				}
				if(way){
					arr[startingLetterY+i][startingLetterX+i] = hiddenWord.substring(letterIndex, letterIndex+1);
				}
				else{
					arr[startingLetterY-i][startingLetterX+i] = hiddenWord.substring(letterIndex, letterIndex+1);
				}
			}
		}
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[0].length;j++){
				if(arr[i][j] == null){
					arr[i][j] = letters[(int)(Math.random()*26)];
				}
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		
		
	}
}
