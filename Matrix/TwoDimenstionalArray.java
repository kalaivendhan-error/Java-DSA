package Matrix;

public class TwoDimenstionalArray {
	
	static int[][] swapColumn(int[][] arr) {
		int i=0; int j=arr[0].length-1;
		while(i<j) {
		for(int k=0; k<arr.length; k++) {
			int temp = arr[k][i];
			arr[k][i] =arr[k][j];
			arr[k][j] =temp;
			
		}
		i++;
		j--;
		}
		return arr;
	}

	static int[][] transpose(int[][] arr){
		int i=0;
		while(i<arr.length) {
		    for (int j = 0; j <= i; j++) {
		    	int temp=arr[i][j];
		        arr[i][j]=arr[j][i];
		        arr[j][i] =temp;
 		    }
		    i++;
		}
		return arr;
	}
	
	public static void main(String[] args) {
		int[][] arr = {{1,2,3},
					{4,5,6},
					{7,8,9}};
		transpose(arr);
		for (int i = 0; i < arr.length; i++) {
		    for (int j = 0; j < arr[i].length; j++) {
		        System.out.print(arr[i][j] + " ");
		    }
		    System.out.println();
		}
	}

}
