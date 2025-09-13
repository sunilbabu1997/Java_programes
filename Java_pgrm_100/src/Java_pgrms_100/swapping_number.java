package Java_pgrms_100;

import java.util.Scanner;

public class swapping_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String day;
		String [] days = {"Monday","Thuesday","Wednesday","Thursday","Friday"};
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the day of the week");
		day = scanner.nextLine();
		
		boolean isweekday = false;
		for(String d : days) {
			if(d.equalsIgnoreCase(day)) {
				isweekday = true;
				break;
			}
			
			}
		if(isweekday) {
			System.out.println("uff its a weekday");
		}
		else {
			System.out.println("yay its a weekend");
		}
		}
		

	
}
