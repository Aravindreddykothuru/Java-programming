package JAVA_PROGRAMMING;
import java.util.Scanner;
public class least_common_multiple {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first number :");
		int a = sc.nextInt();
		System.out.println("enter the second number :");
		int b = sc.nextInt();
		int gcd =findGCD(a,b);
		int lcm = (a*b)/gcd;
		System.out.println("lcm of a and b is :"+lcm);
		
	}
	public static int findGCD(int a,int b) {
		if (b==0) {
			return a;
		}
		return findGCD(b,b%a);
		
	}


}
