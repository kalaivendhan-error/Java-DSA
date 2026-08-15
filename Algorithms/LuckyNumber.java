package Algorithms;

public class LuckyNumber {
	
	static boolean isLucky(int num, int count) {
		while(count<num) {
			if(num%count==0) {
				System.out.println(num);
				System.out.println(count);
				return false;
			}
			num=num -(num/2);;
			count++;
		}
		return true;
	}

	public static void main(String[] args) {
		System.out.println(isLucky(11,2));
	}

}
