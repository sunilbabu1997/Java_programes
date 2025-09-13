package Java_pgrms_100;

import java.util.Scanner;

public class verify_number_even_odd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int number;
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Enter the number");
//		number = scanner.nextInt();		
//		if(number % 2 == 0) {
//			System.out.println("Given number is even");	
//		}
//		else {
//			System.out.println("Given number is odd");
//		}
		
		int number;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number");
		number = scanner.nextInt();	
		switch(number % 2) {
		case 0:
			System.out.println("given number is even");
			break;
		case 1:
			System.out.println("Given number is odd");
			break;

	}
		}

}
