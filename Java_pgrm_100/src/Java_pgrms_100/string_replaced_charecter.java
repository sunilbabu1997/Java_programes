package Java_pgrms_100;

public class string_replaced_charecter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "sunilnilbabu";
		int length = name.length();
		String result = "";
		for (int i = 0; i < length; i++) {
			char ch = name.charAt(i);
			boolean isreapeat = false;

			for (int j = 0; j < result.length(); j++) {
				if (result.charAt(j) == ch) {
					isreapeat = true;
					break;

				}
			}

			if (isreapeat) {
				result = result + "$";
			} else {
				result = result + ch;
			}

		}
		System.out.println(result);
	}

}
