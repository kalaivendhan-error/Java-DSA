package Algorithms;
import java.util.Scanner;
public class CountNumber {
	
	static int count(int n) {
		int count=0;
//		while(n>0) {
//			n/=10;
//			count++;
//		}
//		return count;
		
		String[] arr=Integer.toString(n).split("");
		count=arr.length;
		return count;
	}

	static int recursionCount(int n) {
		if(n==0) {
			return 0;
		}	
		return 1 + recursionCount(n/10);
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		scan.close();
		System.out.println(recursionCount(n));
	}

}
