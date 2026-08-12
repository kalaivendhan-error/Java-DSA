package Algorithms;
import java.util.Scanner;

public class BinaryToDecimal {
	
	static int binaryToDecimal(String ip) {
		int res=0;
		int powerOfTwo=1;
		for(int i=ip.length()-1; i>=0; i-- ) { 
			if(ip.charAt(i)=='1') {
				res=res + powerOfTwo;
			}
			powerOfTwo=powerOfTwo*2;
		}
		return res;
	}

	static String decimalToBinary(int n) {
		String res="";
		while(n>=1) {
			int reminder=n%2;
			res=reminder + res;
			n=n/2;
		}
		return res;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		int dec =scan.nextInt();
		scan.close();
		System.out.println(decimalToBinary(dec));
	}

}
