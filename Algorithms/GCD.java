package Algorithms;
import java.util.Scanner;

public class GCD {
	
	static int brootForce(int a, int b) {
		for (int i=Math.min(a, b); i>=1; i--) {
			if(a%i==0 && b%i==0) {
				return i;
			}
		}
		
		return 1;
	}
	
	
	static int gcd(int a, int b) {
		
		for(int i=Math.min(a, b)/2; i>=1; i-- ) {
			if(a%i==0 && b%i==0) {
				return i;
			}
		}
		return a;
	}
	
	
	static int gcdBest(int a, int b) {  //Garbriel Lame  O(log(min(a.b)))
		if(a==b) {return a;}
		while(a!=0 && b!=0) {
			if(a>b) {
				a=a%b;
			}else {
				b=b%a;
			}
		}
		if(a==0) {return b;}
		else {return a;}
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		scan.close();
		System.out.println(gcdBest(a,b));
	}

}
