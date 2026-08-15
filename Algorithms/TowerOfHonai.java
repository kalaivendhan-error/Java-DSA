package Algorithms;

public class TowerOfHonai {
	
	static void Move(int n, String left,String helper, String right ) {
		System.out.println("move disk " +n + " from " +left + " to "+right);
	}
	
	static void towerOfHonai(int n, String A, String B, String C) {
	
		if(n==1) {
			System.out.println("move disk " +n + " from " +A + " to "+C);
			return ;
		}
		towerOfHonai(n-1, A, C, B);
		System.out.println("move disk " +n + " from " +A+ " to "+C);
		towerOfHonai(n-1,B,A,C);
	}
	

	public static void main(String[] args) {
		String A="A";
		String B="B";
		String C="C";
		towerOfHonai(3, A, B, C);
	}
}
