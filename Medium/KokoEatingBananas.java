// Problem: Koko Eating Bananas
// Approach: Binary search the minimum feasible eating speed using a time-based feasibility check.
// Time Complexity: O(n log M)
// Space Complexity: O(1)
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = Arrays.stream(piles).max().getAsInt();
        while(left<=right){
            int mid = left + (right-left)/2;
            long totalHours = 0;
            for(int i=0;i<piles.length;i++){
                int num = piles[i];
                totalHours+= ((long)num + mid - 1)/mid;
            }
            if(totalHours>h){
                left = mid+1;
            }
            else{
                right = mid - 1;
            }
        }
        return left;
    }
}
