package Java_pgrms_100;

public class add_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 54320;
		int sum = 0;
		while(number != 0)  // Corrected condition
		{
			 sum =sum+number%10;   // Add the last digit to the sum
			number = number/10;    // Remove the last digit
		}
		System.out.println("The value of add the sum value is "+sum);
		
		
		
		
		
		}
	}

