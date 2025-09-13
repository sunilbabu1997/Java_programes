package Java_pgrms_100;

import java.util.Arrays;

public class command_line_argument {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		for (String t : args) {
//			System.out.println(t);
//		}
//		System.out.println("sjvnskjvnsjnkjf");
		
		String s = "apple,banana,orange";
		String[] fruits = s.split(",");
		System.out.println(Arrays.toString(fruits)); // ["apple", "banana", "orange"]

		String joined = String.join("-", fruits);
		System.out.println(joined); // "apple-banana-orange"
		 String formatted = String.format("Name: %s, Age: %d", "Alice", 25);
		System.out.println(formatted); // "Name: Alice, Age: 25"
		

	}

}
