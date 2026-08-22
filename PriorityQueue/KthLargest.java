package PriorityQueue;
import java.util.PriorityQueue;
import java.util.Collections;

// lc:215
public class KthLargest {
	
	static int kthLargest(int[] nums, int k) {
		PriorityQueue<Integer> minHeap = new PriorityQueue<>();
		
		for(int num: nums) {
			minHeap.offer(num);
			if(minHeap.size() > k) {
				minHeap.poll();
			}
		}
				
		return minHeap.peek();
	}
	
	static int kthSmallest(int[] nums, int k) {
		PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
		
		for(int num: nums) {
			maxHeap.offer(num);
			if(maxHeap.size() > k) {
				maxHeap.poll();
			}
		}
				
		return maxHeap.peek();
	}
	
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7};
		System.out.println(kthLargest(arr,2));
		System.out.println(kthSmallest(arr,2));
	}

}
