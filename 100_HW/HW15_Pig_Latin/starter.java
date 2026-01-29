/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Sentence: ");
		String inputSentence = sc.nextLine();
		System.out.println("Here's your sentence in pig latin!");
		int x = 0;
		String vowels = "aeiouAEIOU";
		while(x<inputSentence.length()){
			int y = inputSentence.indexOf(" ", x);
			String word;
			if(y==-1){
				word = inputSentence.substring(x);
			}
			else{
				word = inputSentence.substring(x, y);
			}
			String pig = "";
			if(word.length()>0){
				String one = word.substring(0, 1);
				String two = "";
			
				if(word.length()>1){
					two = word.substring(1, 2);
				}
				if(vowels.indexOf(one) != -1){
					pig = word + "-way";
				}
				else if(word.length()>2 && vowels.indexOf(one)==-1 && vowels.indexOf(two)==-1){
					pig = word.substring(2) + one + two + "-ay";
				}
				else{
					pig = word.substring(1) + one + "-ay";
				}
			}
			System.out.print(pig + " ");
			if (y == -1) break;
            x = y + 1;
		}
		
		
	}
}
