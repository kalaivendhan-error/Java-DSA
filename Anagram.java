package HashMap;
import java.util.HashMap;
public class Anagram {
	
	static boolean anagram(String str1, String str2) {
		
		HashMap <Character, Integer> hash = new HashMap<>();
		if(str1.length()!=str2.length()) {
			return false;
		}
		else {
			for(int i=0; i<str1.length(); i++) {
//				if(hash.containsKey(str1.charAt(i))) {
//					int freq =hash.get(str1.charAt(i));
//					hash.put(str1.charAt(i), ++freq);
//				}else {
//					hash.put(str1.charAt(i), 1);
//				}
				
				hash.put(str1.charAt(i), hash.getOrDefault(str1.charAt(i), 0)+1);
				hash.put(str2.charAt(i), hash.getOrDefault(str2.charAt(i), 0)-1);
				
				
//				if(hash.containsKey(str2.charAt(i))) {
//					int freq =hash.get(str2.charAt(i));
//					hash.put(str2.charAt(i), --freq);
//				}else {
//					hash.put(str2.charAt(i), -1);
//				}
			}
		}
		System.out.println(hash);
		for(int n: hash.values()) {
			if(n!=0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "listen";
		String str2 = "ntesil";
		System.out.println(anagram(str1, str2));
	}

}
