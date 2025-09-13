package Java_pgrms_100;

import java.util.Scanner;

public class inpit_using_scanner_pgrm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a;
		float b;
		String s;
		
		Scanner in = new Scanner(System.in);
//		If you want to enter the string before only we can
		System.out.println("Enter a string");
		 s = in.nextLine();
		 System.out.println("You entered string "+s);
		 
		System.out.println("Enter a integer");
		a = in.nextInt();
		System.out.println("Enterd a integer"+a);
		
		System.out.println("Enter a float value");
		b = in.nextFloat();
		System.out.println("Entered a flaot value"+b);
		
		

	}

}
