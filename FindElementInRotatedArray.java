package Algorithms;
// Leet Code: 33
public class FindElementInRotatedArray {
	
	static int findElement(int[] arr, int target) {
		
		int l=0; int h=arr.length-1; int mid=0;
		
		while(l<=h) {
			mid=(l+h)/2;
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]> arr[l]) {
				if(arr[l]<=target && arr[mid]>target) {
					h=mid-1;
				}else {l=mid+1;}
			}
			else {
				if(arr[h]>=target && target > arr[mid]) {
					l=mid+1;
				}else {h=mid-1;}
			}
		}
		return -1;
	}
	
	public static void main(String[] args) {
		int[] arr= {4,8,12,15,19,1,3};
		System.out.println(findElement(arr, 15));
	}

}
