package Stack;
import java.util.Stack;

public class ValidParenthesis {
	
	static boolean validParenthesis(String str) {
		
		Stack<Character> res = new Stack<>();
		
		for(int i=0; i<str.length(); i++) {
			if(res.isEmpty())  {
				res.push(str.charAt(i));
			}
			else {
				if((int)str.charAt(i) == (int)res.peek()+1 || (int)str.charAt(i) == (int)res.peek()+2) {
					res.pop();
				}else {
					res.push(str.charAt(i));
				}
			}
		}
		
		if(res.isEmpty()) {
			return true;
		}else {
			return false;
		}
	}
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(validParenthesis("{([()])}"));
	}

}
