// Problem: 1011. Capacity To Ship Packages Within D Days
// Approach: Binary search the minimum feasible capacity using a greedy day-counting simulation.
// Time Complexity: O(n log S)
// Space Complexity: O(1)
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = Arrays.stream(weights).max().getAsInt();
        int right = Arrays.stream(weights).sum();
        while(left<=right){
            int mid = left + (right - left)/2;
            int day = 1;
            int totWeight = 0;
            for(int i=0;i<weights.length;i++){
                int weight = weights[i];
                if(totWeight+weight>mid){
                    day+=1;
                    totWeight = weight;
                }
                else{
                    totWeight+=weight;
                }
            }
            if(day>days){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }
        return left;
    }
}
