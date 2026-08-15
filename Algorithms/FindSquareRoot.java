package Algorithms;

public class FindSquareRoot {
	static int  squareRoot(int n) {
		int i=1;
		while(i>0) {
			if(n/i==i) {
				return i;
			}
			else if(n/i<i) {
				return i-1;
			}else {
				i++;
			}	
		}
		return -1;
	}
	
	public static void main(String[] args) {
		System.out.println(squareRoot(0));
	}

}
