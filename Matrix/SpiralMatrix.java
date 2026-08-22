package Matrix;

public class SpiralMatrix {
	
	static void spiralMatrix(int[][] arr) { 
		int top=0;
		int bottom=arr.length-1;
		int start=0;
		int end=arr[0].length-1;
		
		while(top<=bottom && start<=end) {
			for(int i=start; i<=end; i++) {
				System.out.println(arr[top][i]);
			} top++;
			
			for(int i=top; i<=bottom; i++) {
				System.out.println(arr[i][end]);
			} end--;
			
			if(!(top<=bottom && start<=end)) {
				break;
			}
			
			for(int i=end; i>=start; i--) {
				System.out.println(arr[bottom][i]);
			} bottom--;
			
			for(int i=bottom; i>=top; i--) {
				System.out.println(arr[i][start]);
			} start++;
			
			
		}
		
	}
	
	public static void main(String[] args) {
//		int[][] arr= {{1,2,3,4}, {12,13,14,5},{11,16,15,6},{10,9,8,7} };
		int[][] arr2={{1,2,3,4}, {5,6,7,8},{9,10,11,12}};
		spiralMatrix(arr2);
	}

}
