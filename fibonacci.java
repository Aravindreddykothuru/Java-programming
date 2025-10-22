package JAVA_PROGRAMMING;
import java.util.*;
public class fibonacci {
public static void main(String []args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("enter range");
	int firstnum = 0;
	int secondnum = 1;
			for (int i=1; i<=10 ;i++) {
			System.out.println(firstnum+",");
			int nextnum = firstnum + secondnum; 
			firstnum = secondnum;
			secondnum = nextnum;
			
}

}
}
