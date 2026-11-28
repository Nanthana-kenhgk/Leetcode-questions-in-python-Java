// Problem: Missing Number
// Approach: Calculate the expected sum of numbers from 0 to n using the arithmetic series formula. Subtract the actual array sum to find the missing number.
// Time Complexity: O(n)
// Space Complexity: O(1)
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int i=0;i<=nums.length-1;i++){
            sum+=nums[i];
        }
        return (n*(n+1))/2 - sum;
    }
}
