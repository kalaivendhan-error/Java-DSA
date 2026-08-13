package Algorithms;

public class SlidingWindow {
	
	static int slidingWindow(int arr[], int k){
		int mSum=0;
		int wSum=0;
		
		for(int i=0; i<k; i++) {
			wSum=wSum + arr[i];
		}
		mSum=Math.max(mSum, wSum);
		for(int i=k; i<arr.length; i++) {
			wSum=wSum - arr[i-k] + arr[i];
			mSum=Math.max(wSum, mSum);
		}
		return mSum;
	}

	
	public static void main(String[] args) {
		int[] arr= {2,9,31,-4,21,7};
		System.out.println(slidingWindow(arr, 3));
	}
}
