// Problem: 215. Kth Largest Element in an Array
// Approach: Maintain a min heap of size k containing the k largest elements.
// Time Complexity: O(n log k)
// Space Complexity: O(k)
class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue <Integer> pq = new PriorityQueue<>();
        int i = 0;
        if(k>nums.length){
            return -1;
        }
        for(;i<k;i++){
            pq.add(nums[i]);
        }
        for(;i<nums.length;i++){
            if(pq.peek()<nums[i]){
                pq.poll();
                pq.add(nums[i]);
            }
        }
        return pq.peek();
    }
}
