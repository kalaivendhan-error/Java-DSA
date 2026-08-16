package Stack;
import java.util.Stack;
public class AsteroidCollision {

	static int[] asteroidCollision(int[] arr) { 
		
		Stack<Integer> res = new Stack<>();		
		
		for(int i=0; i<arr.length; i++) {
			if(res.isEmpty()) {
				res.push(arr[i]);
			}
			else{
				if(arr[i]<0) {
					
					if(res.peek()<0) {
						res.push(arr[i]);
						continue;
					}
					int k=(arr[i]*-2)+arr[i];
					
					while( !res.isEmpty() && res.peek()<k ) {
						res.pop();
					}
					
					if(res.isEmpty()) {
						res.push(arr[i]);
					}
					
					if(k==res.peek()) {
						res.pop();
					}
				}
				else if(arr[i]>0) {
					if(res.peek()>0) {
						res.push(arr[i]);
						continue;
					}
					
					if(res.peek()<0) {
						int k=(res.peek()*-2)+res.peek();
						while( !res.isEmpty() && k<arr[i]) {
							res.pop();
							if(res.isEmpty() ) {
								continue;
							}
							k=(res.peek()*-2)+res.peek();
						}
						if(res.isEmpty()) {
							res.push(arr[i]);
						}
						
						if(res.peek()==k) {
							res.pop();
						}
						
					}
					
				}
			}
		}
		System.out.println(res);
		return arr;
	}
	
	public static void main(String[] args) {
		int[] arr = {10,2,-5};
		asteroidCollision(arr);
	}
	
}
