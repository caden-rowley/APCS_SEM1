/*
 *	Author: caden 
 *  Date: 11/5/25
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int x = (int)(Math.random()*(200-51 + 1) + 51);
		int [] arr = new int[x];
		for(int i = 0;i<arr.length;i++){
			arr[i] = (int)(Math.random()*(100-1+1) + 1);
		}
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		int sum = 0;
		
		for(int i = 0; i < arr.length; i++){
			if(arr[i]<min){
				min = arr[i];
			}
			if(arr[i]>max){
				max = arr[i];
			}
			
			sum = sum + arr[i];
			
		}
		System.out.println("Minimum is " + min);
		System.out.println("Maximum is " + max);
		System.out.println("Average is " + (sum/x));
		System.out.println("there are " + arr.length + " numbers in the array.");
		
	}
}
