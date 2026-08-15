package Algorithms;
import java.util.Scanner;

public class IsPowerOfTwo {
	
	static boolean isPowerOfTwo(int n) {
		boolean res=false;
		int m = n & n-1;
		if(m==0) {
			res=true;
		}else{res=false;}
		return res;
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n =scan.nextInt();
		scan.close();
		System.out.println(isPowerOfTwo(n));
		}

}
