package Stack;
import java.util.Stack;
public class RemovingStars {
	
	static void removeStars(String str) { 
		Stack<Character> res = new Stack<>();
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i) != '*') {
				res.push(str.charAt(i));
			}else {
				res.pop();
			}
		}

		System.out.println(res);
		
		
	}
	
	
	public static void main(String[] args) {
		String str ="leet**cod*e";
		removeStars(str);
	}

}
