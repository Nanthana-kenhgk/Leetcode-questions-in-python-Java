// Problem: Maximum Depth of Binary Tree
// Approach: Recursively find the maximum depth of both subtrees and add 1 for the current node.
// Time Complexity: O(n)
// Space Complexity: O(h)
class Solution {
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return Math.max(left,right) + 1;
    }
}
