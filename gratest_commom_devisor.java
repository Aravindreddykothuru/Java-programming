package JAVA_PROGRAMMING;
import java.util.*;
public class gratest_commom_devisor {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first number :");
		int a = sc.nextInt();
		System.out.println("enter the second number :");
		int b = sc.nextInt();
		int gcd=findGCD(a,b);
		System.out.println("gratest common devisor of " + a +" and " + b +" is "+gcd );
		
		
		
	}
	public static int findGCD(int a ,int b) {
		if (b==0) {
			return a;
		}
		return findGCD(b,a%b);
	}
	
	


	}


