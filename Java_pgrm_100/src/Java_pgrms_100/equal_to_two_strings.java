package Java_pgrms_100;

public class equal_to_two_strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "sunil";
		String name1 = "linus";
		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);
			for (int j = 0; j < name1.length(); j++) {
				char ch1 = name1.charAt(i);
				if (ch == ch1) {
					System.out.println("equal strings");
				} else {
					System.out.println("not equal strings");
				}

			}

		}

	}

}
