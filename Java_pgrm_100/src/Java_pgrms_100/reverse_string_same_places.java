package Java_pgrms_100;

public class reverse_string_same_places {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "my name is sunil";
		String[] word = name.split(" "); //split by spaces
		StringBuilder result = new StringBuilder();
		for(String words: word) {
			StringBuilder sb = new StringBuilder(words);
			result.append(sb.reverse()).append(" "); //reverse each word and append with space
		}
		System.out.println(result.toString().trim());

	}

}
