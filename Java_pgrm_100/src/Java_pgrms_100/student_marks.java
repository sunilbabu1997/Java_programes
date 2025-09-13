package Java_pgrms_100;

import java.util.Scanner;

public class student_marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the student marks (0-100): ");
		marks = scanner.nextInt();
		
		String grade;
		if (marks >= 35 & marks <50) {
			grade = "C Grade";
		}
		else if (marks >=50 && marks <75) {
			grade = "B Grade";
		}
		else if (marks >=75 && marks <100) {
			grade = "A Grade";
		}
		else {
			grade = "Invalid marks.Please enter the values b/w 0-100";
		}
		
		System.out.println("The student grade is "+grade);
	}

}
