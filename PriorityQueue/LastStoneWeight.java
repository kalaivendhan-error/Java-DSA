package PriorityQueue;
import java.util.PriorityQueue;
public class LastStoneWeight {
	static int lastStoneWeight(int[] nums) {
		PriorityQueue<Integer> pq = new PriorityQueue<>();	
		
		for(int  num: nums) {
			pq.offer(num);
		}
		
		while(pq.size()>1) {
			int firstLarger=pq.poll();
			int secondLarger =pq.poll();
			if(firstLarger-secondLarger != 0) {
				pq.offer(firstLarger-secondLarger);
			}
			
		}
		System.out.println(pq);
	return pq.isEmpty() ? 0 : pq.poll();
	}
	
	
	public static void main(String[] args) {
		int[] arr= {1,1,1};
		System.out.println(lastStoneWeight(arr));
	}

}
