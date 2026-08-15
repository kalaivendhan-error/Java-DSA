package HashMap;
import java.util.HashMap;
public class FrequencyCount {
	
	static int freqCount(String str, Character ch) {
		HashMap<Character, Integer> hash = new HashMap<>();
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i)==ch) {
				hash.put(ch, hash.getOrDefault(ch, 0)+1);
			}
		}
		
		return hash.get(ch);
	}
	
	public static void main(String[] args) {
		String name ="CharlesC";
		System.out.println(freqCount(name, 'C'));
	}
}



//HashMap<Character, Integer> freq = new HashMap<>();
//for(char c : str.toCharArray()) {
//    freq.put(c, freq.getOrDefault(c, 0) + 1);
//}
