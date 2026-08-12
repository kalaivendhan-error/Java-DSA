package Algorithms;
import java.util.Scanner;

public class LCM extends GCD {
	
	
	static int brootForce(int a, int b) {
		for(int i=Math.max(a, b); i>0; i++) {
			if(i%a==0 && i%b==0) {
				return i;
			}	
		}
		return a*b;
	}

	static int bestLcm(int a, int b) { //Euclid"s Algorithm
		int gcd =gcdBest(a,b);
		return (a*b)/gcd;  //O(log(min(a,b)))

	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		scan.close();
		System.out.println(bestLcm(a,b));
	}

}
