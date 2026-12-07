// Problem: Daily Temperatures
// Approach: Maintain a decreasing stack of indices. When a warmer temperature is found, pop previous indices and calculate the waiting days.
// Time Complexity: O(n)
// Space Complexity: O(n)
class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int arr[] = new int[n];
        Deque <Integer> stack = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temperatures[i]>temperatures[stack.peek()]){
                int prevIndex = stack.pop();
                arr[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }
        return arr;
    }
}
