package Algorithms;
//Leet Code : 34;
public class FirsstLastOcurrance {
	
	static void function(int[] arr, int n) {
		int[] res= {-1, -1};
		
		int l=0; int h=arr.length-1; int mid;
		while(l<=h) {
			mid=(h+l)/2;
			if(arr[mid]==n) {
				res[0]=mid;
				h=mid-1;
			}
			else if(arr[mid]>n) {
				h=mid-1;
			}else {
				l=mid+1;
			}
		}
		l=0;  h=arr.length-1;  mid=0;
		while(l<=h) {
			mid=(h+l)/2;
			if(arr[mid]==n) {
				res[1]=mid;
				l=mid+1;
			}
			else if(arr[mid]>n) {
				h=mid-1;
			}else {
				l=mid+1;
			}
		}
		
		System.out.println(res[0] + " " +res[1]); 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,3,3,4,5,6};
		function(arr, 3);
	}

}
