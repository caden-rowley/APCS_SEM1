/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		 int [] arr = new int[1001];
		 int x = 3;
		 for(int i=0;i<arr.length;i++){
		 	arr[i] = x;
		 	x+=3;
		 	System.out.println(arr[i]);
		 }
		 int y = 1000;
		 for(int i=0;i<arr.length;i++){
		 	arr[i] = y;
		 	y--;
		 	System.out.println(arr[i]);
		 }
	}
}
