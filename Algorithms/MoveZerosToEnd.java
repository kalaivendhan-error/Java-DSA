package Algorithms;
//Leet Code: 283;
public class MoveZerosToEnd {
	static void moveZerosToEnd(int[] arr) {
		int i=0;
		int j=0;
		for( ;i<arr.length; i++) {
			if(arr[i]!=0) {
				int temp=arr[j];
				arr[j]=arr[i];
				arr[i]=temp;
				j++;
			}
		}
		System.out.println(j-1);
	}
	
	public static void main(String[] args) {
		int[] arr= {0,1,0,0,0,0,0,0};
		moveZerosToEnd(arr);
		for(int k=0; k<arr.length; k++) {
			System.out.print(arr[k]+" ");
		}
	}
}
