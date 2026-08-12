package Algorithms;

public class SecondLarger {
	static int secondLargest(int[]  arr){
        int first=arr[0];
        int second=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>first){
                second=first;
                first=arr[i];
                continue;
            }
            if(arr[i]>second){
                second=arr[i];
            }
        }
        return second;
    }
	
	public static void main(String[] args) {
		int[] arr= {2,5,7,35,24,9,42};
		System.out.println(secondLargest(arr));
	}
}
