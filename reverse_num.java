package JAVA_PROGRAMMING;
import java.util.*;
public class reverse_num {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the digits :");
		int n=sc.nextInt();
		int rev=0;
		while (n>0) {
			rev = rev *10 +(n%10);
			n /=10;
		}
		System.out.println("reverse the number :"  );
		
	}

}

