package Algorithms;

public class RotateAnArray {
	
	static int[] reverse(int[] arr, int l, int h) {
		while(l<h) {
			int temp =arr[l];
			arr[l]=arr[h];
			arr[h]=temp;
			l++;
			h--;
		}
		return arr;
	}
	
	static void rotateAnArray(int[] arr, int n) {
		reverse(arr, 0, n-1);
		reverse(arr,n,arr.length-1);
		reverse(arr, 0, arr.length-1);
	}

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8};
		rotateAnArray(arr,3);
		for(int k=0; k<arr.length; k++) {
			System.out.print(arr[k]+ " ");
		}
	}

}
