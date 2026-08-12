package Algorithms;
//Leet Code: 26
public class RemoveDuplicates {
	
	static void removeDuplicates(int[] arr) {
		int i=1;
		int j=0;
		
		for( ; i<arr.length; i++) {
			if(arr[j] != arr[i]) {
				j++;
				arr[j]=arr[i];
			}
		}
		System.out.println(j);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,1,2,3,3,4};
		removeDuplicates(arr);
		
		for(int k=0; k<arr.length; k++) {
			System.out.print(arr[k]+" ");
		}
	}

}
