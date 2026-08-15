package Algorithms;
//Leet Code: 4
public class MedianOfSortedArray {
	
	static float medianOfSortedArray(int[] arr1, int[] arr2) {
		
		if(arr1.length > arr2.length) {
			return medianOfSortedArray(arr2, arr1);
		}
		
		int l=0; int h=arr1.length;
		int mid1=(h+l)/2;
		while(l<=h) {
			
			int mid2=((arr1.length+arr2.length+1)/2)-mid1;
			
			int l1=(mid1==0) ? Integer.MIN_VALUE : arr1[mid1-1];
			int l2=(mid2==0) ? Integer.MIN_VALUE : arr2[mid2-1];
			int r1=(mid1==arr1.length) ? Integer.MAX_VALUE : arr1[mid1];
			int r2=(mid2==arr2.length) ? Integer.MAX_VALUE : arr2[mid2];
			
			if(l1<=r2 && l2<=r1) {
				if((arr1.length+arr2.length)%2==0) {
					return (float)(Integer.min(r1, r2) + Integer.max(l1, l2))/2;
				}else {
					return Integer.max(l1, l2);
				}
			}
			else if(l1>r2) { //move mid to left part
//				h=mid1-1;
				mid1--;
			}else { //move mid to right part
//				l=mid1+1;
				mid1++;
			}
		}
		return 0;
	}
	
	public static void main(String[] args) {
		int[] arr1= {1,3,8,17};
		int[] arr2= {5,6,7,19,21};
		System.out.println(medianOfSortedArray(arr1, arr2));
	}

}
