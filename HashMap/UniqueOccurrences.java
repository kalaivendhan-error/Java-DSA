package HashMap;
import java.util.HashMap;
import java.util.HashSet;
public class UniqueOccurrences {
	static boolean uniqueOccurance(int[] arr) {
		HashMap<Integer, Integer> hash = new HashMap<>();
		
		for( int n : arr) {
			hash.put(n, hash.getOrDefault(n, 0)+1);
		}
		HashSet<Integer> set= new HashSet<>();
		for(int k: hash.values()) {
			set.add(k);
		}
		if(hash.size()==set.size()) {
			return true;
		}else {
			return false;
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr= {1,2,2,3,3,3,2};
		System.out.println(uniqueOccurance(arr));
	}
}
