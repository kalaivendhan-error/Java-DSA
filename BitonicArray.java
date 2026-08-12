package Algorithms;

public class BitonicArray {
	
	static int bitonicIndex(int[] arr) {
		int mid=0; int l=0; int r=arr.length-1;
		while(l<=r) {
			mid=(r+l)/2;
			if(arr[mid]> arr[mid+1] && arr[mid]> arr[mid-1]) {
				return mid;
			}
			else if( arr[mid]< arr[mid+1] && arr[mid]> arr[mid-1] ) {
				l=mid;
			}else {
				r=mid;
			}
		}
		return -1;
	}
	
	static int ascendingBinarySearch(int[] arr, int target, int bitonic_index) {
		
		int l=0; int r=bitonic_index-1; int mid=0;
		
		while(l<=r) {
			mid=(l+r)/2;
			if(arr[mid]==target) {
				return mid;
			}
			if(arr[mid]>target) {
				r=mid-1;
			}else {
				l=mid+1;
			}
		}
		return -1;
	}
	
	static int descendingBinarySearch(int[] arr, int target, int bitonic_index) {
		
		int r=arr.length-1; int l=bitonic_index+1; int mid=0;
		
		while(l<=r) {
			mid=(l+r)/2;
			if(arr[mid]==target) {
				return mid;
			}
			if(arr[mid]>target) {
				l=mid+1;
			}else {
				r=mid-1;
			}
		}
		return -1;
	}

	
	static int bitonicSearch(int[] arr, int target, int bitonic_index) {
		if(arr[bitonic_index]==target) {
			return bitonic_index;
		}
		else if(target>arr[bitonic_index]) {
			return -1;
		}
		int res =descendingBinarySearch(arr, target, bitonic_index);
		if(res!= -1) {
			return res;
		}else {
			return ascendingBinarySearch(arr, target, bitonic_index);
		}
	}
	

	 
	
	public static void main(String[] args) {
		int[] arr= {1,2,5,9,10,25,23,17,4};
		int bitonic_index=bitonicIndex(arr);
		System.out.println(bitonicSearch(arr, 27, bitonic_index));
	}
	
}
