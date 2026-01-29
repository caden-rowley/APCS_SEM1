/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;



class starter {
	public static int rowAverage(int whichRow, int [][] arr){
		int x=0;
		for(int i=0;i<arr[0].length;i++){
			x+=arr[whichRow-1][i];
		}
		x/=arr[0].length;
		return x;
	}
	public static int arrayAverage(int[][]arr){
		int x = 0;
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[0].length;j++){
				x+=arr[i][j];
			}
		}
		return x/=arr.length*arr[0].length;
	}
	public static void printValues(int[][]arr){
		System.out.println();
		for(int i=0;i<arr.length;i++){
			for(int j=0;j<arr[0].length;j++){
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Rows: ");
		int rows = sc.nextInt();
		System.out.print("Columns: ");
		int columns = sc.nextInt();
		int [][] arr = new int[rows][columns];
		System.out.println();
		for(int i=0;i<rows;i++){
			for(int j=0;j<columns;j++){
				arr[i][j] = (int)(Math.random()*10+1);
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("\nWhat row would you like average of: ");
		int whichRow = sc.nextInt();
		
		System.out.println("\n" + rowAverage(whichRow, arr) + " is the average of row #" + whichRow + "\n");
		System.out.println(arrayAverage(arr) + " is the average of the array\n");
		printValues(arr);
		


		
	}
	
}
