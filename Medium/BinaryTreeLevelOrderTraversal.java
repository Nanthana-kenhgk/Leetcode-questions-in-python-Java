// Problem: Binary Tree Level Order Traversal
// Approach: Use BFS with a queue and track the number of nodes at each level.
// Time Complexity: O(n)
// Space Complexity: O(n)
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        Deque <TreeNode> queue = new ArrayDeque<>();
        ArrayList <List<Integer>> ans = new ArrayList<>();
        if(root==null){
            return ans;
        }
        queue.add(root);
        int count = 1;
        int child = 0;
        while(!queue.isEmpty()){
            ArrayList <Integer> level = new ArrayList<>();
            while(count>0){
                TreeNode current = queue.poll();
                if(current.left!=null){
                    queue.add(current.left);
                    child++;
                }
                if(current.right!=null){
                    queue.add(current.right);
                    child++;
                }
                level.add(current.val);
                count--;
            }
            count = child;
            ans.add(level);
            child = 0;
        }
        return ans;
    }
}
