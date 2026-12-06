// Problem: 424. Longest Repeating Character Replacement
// Approach: Use a sliding window with a frequency array. Shrink the window when replacements needed exceed k, and track the maximum valid window length.
// Time Complexity: O(26n) = O(n), since the alphabet size is fixed.
// Space Complexity: O(26) = O(1), for the frequency array.
class Solution {
    public int characterReplacement(String s, int k) {
        int arr[] = new int [26];
        int left = 0;
        int right = 0;
        int maxFreq = 0;
        int maxLen = 0;
        for(;right<s.length();right++){
            char c = s.charAt(right);
            int index = c - 65;
            arr[index]+=1;
            maxFreq = Math.max(maxFreq, arr[index]);
            while(right-left+1-maxFreq>k){
                c = s.charAt(left);
                arr[c-65]-=1;
                maxFreq = 0;
                for(int i=0;i<arr.length;i++){
                    maxFreq = Math.max(maxFreq, arr[i]);
                }
                left++;
            }
            maxLen = Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}
