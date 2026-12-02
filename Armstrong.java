package assignment06;
import java.util.*;
public class Armstrong {
	public static void main(String args[]) {
		Scanner s= new Scanner ( System.in);
		System.out.println("Enter a 3 digit no.:");
		int n = s.nextInt();
		
		int original =n;
		int sum = 0;
				
		while(n>0) {
			int digit = n%10;
			sum = sum +(digit*digit*digit); //  jitne no. of digits in utne baar digits ka multiplication
			
			n =n /10;
		}
		  if (original == sum)
	            System.out.println("Armstrong number");
	        else
	            System.out.println("Not an Armstrong number");
			s.close();
	
	}
}
