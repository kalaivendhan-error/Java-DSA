package Algorithms;

public class Span {
	static int secondLargerSpan(int[] arr){
        int firstLarger=arr[0];
        int secondLarger=arr[0];
        int firstSmaller=arr[0];
        int secondSmaller=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>firstLarger){
                secondLarger=firstLarger;
                firstLarger=arr[i];
            }
            else if(arr[i]>secondLarger){
                secondLarger=arr[i];
            }
            
            if(arr[i]<firstSmaller){
                secondSmaller=firstSmaller;
                firstSmaller=arr[i];
            }
            else if(arr[i]<secondSmaller){
                secondSmaller=arr[i];
            }
        }
        return secondLarger - secondSmaller;
    }
	
	
	public static void main(String[] args) {
		int[] arr= {24,6,8,1,9,25,34,79};
		System.out.println(secondLargerSpan(arr));
	}
}
