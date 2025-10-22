package JAVA_PROGRAMMING;
import java.util.Scanner;
public class sum_natural_of_num {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("give me number limit n :");
		int n = sc.nextInt();
		int sum = 0;
		for (int i=1;i<=n;i++) {
			sum +=i;
			
			
		}
		System.out.println("sum of n natural numbers :" + sum);
	}

}

