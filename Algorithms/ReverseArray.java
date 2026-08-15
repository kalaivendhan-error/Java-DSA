package Algorithms;

public class ReverseArray {
	
	static void reverse(int[] arr) {
		int l=0; int h=arr.length-1;
		while(l<h) {
			int temp =arr[l];
			arr[l]=arr[h];
			arr[h]=temp;
			l++;
			h--;
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,5,6,7};
		String res="";
		reverse(arr);
		for(int i=0; i<arr.length; i++) {
			res=res+" "+arr[i];
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.println(res);
	}

}
