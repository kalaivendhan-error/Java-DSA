package Algorithms;
import java.util.Scanner;

public class TrialingZerosOfFact {
	
	static int trailZores(int n) {
		int res=0;
		int powerOfFive=5;
		
		while(n>=powerOfFive) {
			res=res+n/powerOfFive;
			powerOfFive*=5;
		}
		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan =new Scanner(System.in);
		int n=scan.nextInt();
		scan.close();
		System.out.println(trailZores(n));
	}

}
