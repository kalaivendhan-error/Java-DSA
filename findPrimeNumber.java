package Algorithms;
import java.util.Scanner;

public class findPrimeNumber {
	
	static boolean isPrime(int n) {
		for(int i=2; i<n; i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}

	static void printPrime(int n){  //brootForce
		for(int i=2; i<=n; i++) {
			if(isPrime(i)) {
				System.out.println(i);
			}
		}
	}
	
	static void sieveprintPrime(int n) {
		boolean[] bool = new boolean[n+1];
		
		for(int i=2; i*i<=n; i++) {	
			if(!bool[i]) {
				for(int j=i*2; j<=n; j+=i) {
					bool[j]=true;
				}
			}
		}
		
		for(int k=2; k<=n; k++) {
			if(!bool[k]) {
				System.out.println(k);
			}
		}
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
		scan.close();
		sieveprintPrime(a);
	}

}
