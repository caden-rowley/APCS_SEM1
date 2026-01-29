/* 
    Lecture note example - Methods
*/
import java.util.Scanner;
class LectureMethod{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number 1:");
        int num1 = sc.nextInt();
        System.out.print("Number 2:");
        int num2 = sc.nextInt();
        
        System.out.println(squared(num1));
        System.out.println(squared(num2));
        System.out.println(absolutevalue(num1));
        System.out.println(absolutevalue(num2));
        
	}
	public static int squared(int a){
	    int answer = a*a;
	    return answer;
	}
	public static int absolutevalue(int a){
	    if(a < 0)
            return -a;
        else
            return a;
	}
}