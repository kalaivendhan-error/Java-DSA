package Algorithms;

public class CeilAndFloor {
	
	static int ceil(int[] arr, int target) {
		int l=0;  int r=arr.length-1; int mid=0;
		while(l<=r) {
			mid=(l+r)/2;
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]< target) {
				l=mid+1;
			}else {
				r=mid-1;
			}
		}
		if(r>0) {
			return arr[r];
		}else {
			return -1;
		}
	}
	
	static int floor(int[] arr, int target) {
		int l=0;  int r=arr.length-1; int mid=0;
		while(l<=r) {
			mid=(l+r)/2;
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]< target) {
				l=mid+1;
			}else {
				r=mid-1;
			}
		}
		if(l<arr.length-1) {
			return arr[l];
		}else {
			return -1;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {2,4,6,8,10,48,54,69,73};
		int target=11;
		System.out.println(ceil(arr, target));
		System.out.println(floor(arr, target));
		
	}

}
