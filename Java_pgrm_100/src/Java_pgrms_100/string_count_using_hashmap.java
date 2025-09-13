package Java_pgrms_100;

import java.util.HashMap;

public class string_count_using_hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "sunilbabu";
		char[] ch = name.toCharArray();
		int length = name.length();
		HashMap<Character, Integer> hash = new HashMap<>();
		for(int i=0;i<length;i++) {
			int count = 1;
			char currentchar = ch[i];
			if(hash.containsKey(currentchar)) {
				count = hash.get(currentchar);
				hash.put(currentchar, count+1);
			}
			else {
				hash.put(currentchar, count);
			}
			
			
		}
		System.out.println(hash);
		
	}

}
