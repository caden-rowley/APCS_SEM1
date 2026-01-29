package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?
	
	public Spiderman(){
		
	}
	public Spiderman(String n){
		actor = n;
		
	}
	public Spiderman(int a){
		age = a;
	}
	public Spiderman(String n, int a){
		actor = n;
		age = a;
	}
	public Spiderman(String n, int a, String v){
		actor = n;
		age = a;
		villain = v;
	}
	
	
	public int getAge(){
		return age;
	}	
	public String getActor(){
		return actor;
	}
	public String getVillain(){
		return villain;
	}
	
	public void setActor(String a){
		actor = a;
	}
	public void setAge(int a){
		age = a;
	}
	public void setVillain(String a){
		villain = a;
	}
	
	// ---------------------------------------
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	


	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
