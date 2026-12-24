package PrintMultipulesOf5;

import java.util.Scanner;

public class Multipules {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number :");
		int n = sc.nextInt();
		
		int count = 0;
		for(int i = 1; i<=n ;i++) {
			
			if(i%5 == 0) {
				count++;
			}
		}System.out.println("Multiples of 5:"+count);
			
	}
}
