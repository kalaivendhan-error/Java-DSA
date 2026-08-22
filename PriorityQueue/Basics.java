package PriorityQueue;
import java.util.PriorityQueue;
import java.util.Collections;

public class Basics {
	
	static void basics() {
		
	// MinHeap - smallest at top
	PriorityQueue<Integer> minHeap = new PriorityQueue<>();
//	PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder()); //maxHeap

	// Add  O(log n)
	minHeap.add(10);  //throws exceptions
	minHeap.offer(5); // same as add, but doesn't throw error if fails
	minHeap.offer(20);
	minHeap.offer(3);

	// Output: [3, 5, 20, 10] - internal order, but top is smallest
	System.out.println(minHeap);

	// Peek - see top without removing
	System.out.println(minHeap.peek()); // 3
	System.out.println(minHeap.element()); //throws exceptions if empty

	// Poll - remove top  O(log n)
	System.out.println(minHeap.poll()); // 3, removes it
	System.out.println(minHeap.peek()); // 5 now  throws exception error
	System.out.println(minHeap.remove(20));// remove particular element

	// Size
	System.out.println(minHeap.size()); // 3
	System.out.println(minHeap.isEmpty()); // false
	
	//Some methods
	
	minHeap.contains(20);
	minHeap.toArray();
	minHeap.clear();
	minHeap.iterator();
	
	}
}
