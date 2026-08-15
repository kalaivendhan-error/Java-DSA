package HashMap;
//import java.util.ArrayList;
import java.util.*;
public class Differences {
	
	static List<List<Integer>> diff(int[] nums1, int[] nums2){
		List<List<Integer>> res = new ArrayList<>();
		HashSet<Integer> set1 = new HashSet<>();
		HashSet<Integer> set2 = new HashSet<>();
		
		for(int num: nums1) {
			set1.add(num);
		}
		
		for(int num: nums2) {
			set2.add(num);
		}
		
		List<Integer> res1 = new ArrayList<>();
		List<Integer> res2 = new ArrayList<>();
		
		for(int k: set1) {
			if(!set2.contains(k)) {
				res1.add(k);
			}
			
		}
		
		for(int m: set2) {
			if(!set1.contains(m)) {
				res2.add(m);
			}
			
		}
		res.add(res1);
		res.add(res2);
		
		return res;
	}
	
	public static void main(String[] args) {
		int nums1[] = {1,2,3};
		int nums2[] = {2,4,6};
		
		System.out.println(diff(nums1, nums2));
	}

}
