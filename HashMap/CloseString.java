package HashMap;
import java.util.*;
public class CloseString {
	
	static boolean closeString(String str1, String str2) {
		HashMap<Character, Integer> hash1 = new HashMap<>();
		HashMap<Character, Integer> hash2 = new HashMap<>();
		
		if(str1.length() != str2.length()) {
			return false;
		}else {
			for(int i=0; i<str1.length(); i++) {
				hash1.put(str1.charAt(i), hash1.getOrDefault(str1.charAt(i), 0) +1);
				hash2.put(str2.charAt(i), hash2.getOrDefault(str2.charAt(i), 0) +1);
			}
			
			List<Integer> list1 = new ArrayList<>();
			List<Integer> list2 = new ArrayList<>();
			
			for(int n: hash1.values()) {
				list1.add(n);
			}
			
			for(int k: hash2.values()) {
				list2.add(k);
			}
			
			List<Character> ch1 = new ArrayList<>();
			List<Character> ch2 = new ArrayList<>();
			
			for(char n: hash1.keySet()) {
				ch1.add(n);
			}
			
			for(char k: hash2.keySet()) {
				ch2.add(k);
			}
			Collections.sort(ch1);
			Collections.sort(ch2);
			if(!ch1.equals(ch2)) {
				return false;
			}
			Collections.sort(list1);
			Collections.sort(list2);
			if(!list1.equals(list2)) {
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		String str1 ="cabbba";
		String str2 ="abbccc";
		System.out.println(closeString(str1, str2));
	}

}
