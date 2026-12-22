// Problem: Balanced Binary Tree
// Approach: Use postorder DFS to calculate subtree heights and return -1 immediately if an imbalance is detected.
// Time Complexity: O(n)
// Space Complexity: O(h)
class Solution {
    public boolean isBalanced(TreeNode root) {
        int diff = depth(root);
        if(diff<0){
            return false;
        }
        return true;
    }
    public int depth(TreeNode root){
        if(root==null){
            return 0;
        }
        int left = depth(root.left) + 1;
        int right = depth(root.right) + 1;
        if(Math.abs(left-right)>1){
            return -1;
        }
        return Math.max(left,right);
    }
}
