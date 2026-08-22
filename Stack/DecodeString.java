package Stack;
import java.util.Stack;

// lc: 394


public class DecodeString {
	
//	static String decodeString(String str) {
//		Stack<Integer> numStack= new Stack<>();
//		Stack<String> charStack = new Stack<>();
//		String res="";
//
//		
//		for(char ch: str.toCharArray()) {
//			
//			if(Character.isDigit(ch)) {
//				int num=0;
//				num=num*10+(ch-'0');
//				numStack.push(num);
//			}
//			else {
//				if(ch==']') {
//					String temp="";
//					while( !charStack.peek().equals("[")) {
//						temp=charStack.peek()+temp;
//						charStack.pop();
//					}
//					temp=temp.repeat(numStack.peek());
//					charStack.pop();
//					if(charStack.isEmpty()){
//						res=res+temp;
//					}else{
//						charStack.push(temp);
//					}
//					numStack.pop();
//				}else {
//					charStack.push(ch+ "");
//				}
//			}
//		}		
//		return res;
//	}
	
	
	static String chatgpt(String str) {
		int num = 0;
		Stack<Integer> numStack= new Stack<>();
		Stack<String> charStack = new Stack<>();
		String res="";

		for(char ch : str.toCharArray()) {

		    if(Character.isDigit(ch)) {
		        num = num * 10 + (ch - '0');
		    }

		    else if(ch == '[') {
		        numStack.push(num);
		        num = 0;
		        charStack.push("[");
		    }

		    else if(ch == ']') {

		        String temp = "";

		        while(!charStack.peek().equals("[")) {
		            temp = charStack.pop() + temp;
		        }

		        charStack.pop();

		        int count = numStack.pop();

		        temp = temp.repeat(count);

		        if(charStack.isEmpty()) {
		            res += temp;
		        }
		        else {
		            charStack.push(temp);
		        }
		    }

		    else {
		        charStack.push(ch + "");
		    }
		}
		
		return res;
	}
	
	public static void main(String[] args) {
		String str="3[a2[c]]";
		String lc="100[leetcode]";
		System.out.println(chatgpt(lc));
//		System.out.println((Integer)'2');
//		System.out.println(Character.isDigit(str.charAt(1)));
	}
	
}
