package SumOfDigits;

import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number :");
		int n = sc.nextInt();
		
		int rem = 0;
		int sum = 0;
		
		while(n>0){
			
			rem = n%10;
			sum = sum + rem;
			n = n/10;
		}
		System.out.println("Sum of digits:"+sum);
	}
}
