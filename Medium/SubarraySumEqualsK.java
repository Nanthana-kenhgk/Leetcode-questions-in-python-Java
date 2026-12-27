// Problem: 560. Subarray Sum Equals K
// Approach: Use prefix sums and a HashMap to count previous prefix sums that form subarrays with sum k.
// Time Complexity: O(n) expected
// Space Complexity: O(n)
class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);

        int runningSum = 0;
        int count = 0;

        for (int num : nums) {
            runningSum += num;
            count += prefixCount.getOrDefault(runningSum - k, 0);
            prefixCount.put(runningSum, prefixCount.getOrDefault(runningSum, 0) + 1);
        }
        return count;
    }
}
