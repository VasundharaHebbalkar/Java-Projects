package PrintSquaresFrom1to10;

import java.util.Scanner;

public class Number {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number :");
		int n = sc.nextInt();
		int square = 0;
		
		for(int i = 1;i <= 10;i++) {
			
			square = n*n;
		}
		System.out.println("Square of number :"+ square);
	}
}
