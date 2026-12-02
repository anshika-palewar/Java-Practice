package assignment06;
import java.util.*;
public class Palindrome {
	public static void main(String args[]) {
		Scanner s = new Scanner(System .in);
		System.out.println("Enter a Number : ");
		int n=s.nextInt();
		 
		int original= n;
		int rev = 0;
		 while(n>0){
			 int digit = n%10;
			 rev = rev*10+digit;
			 n= n/10;
			 }
		 System.out.println(" The Reverse of no. is = "+rev);
		 
		 if (original==rev) 
			 System.out.println(" The no. is Palindrome");
		 else 
			 System.out.println(" The no. is not a Palindrome");
		 s.close();
		 }
	
		
	}


