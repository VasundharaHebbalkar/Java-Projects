package PalindromeNumber;

import java.util.Scanner;

public class Number {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number :");
		int n = sc.nextInt();
		int rev = 0 ;
		int rem = 0;
		int temp = n;
		
		 while (n > 0) {
	            rem = n % 10;
	            rev = rev * 10 + rem;
	            n = n / 10;
	        }
		 
		 if(temp == rev) {
			 
			 System.out.println("Number is palindrome");
		 }else {
			 
			 System.out.println("Number is not palindrome");
		 }

	}
}
