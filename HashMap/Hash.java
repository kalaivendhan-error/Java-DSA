package HashMap;
import java.util.HashMap;


public class Hash {
	public static void main(String[] args) {
		HashMap<String, Integer> hash = new HashMap<>();
		
		hash.put("a",67);
		hash.put("b", 68);
		hash.put("c", 100);
		hash.put("c", 200);
		
		System.out.println(hash.get("a"));
		
		System.out.println(hash.containsKey("a"));
		System.out.println(hash.containsValue(69));
		
		hash.remove("a");
		
		System.out.println(hash);
	}

}
