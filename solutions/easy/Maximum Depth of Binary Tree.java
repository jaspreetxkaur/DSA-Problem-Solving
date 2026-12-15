// Title: Maximum Depth of Binary Tree
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/maximum-depth-of-binary-tree/

 */
class Solution {
    public int maxDepth(TreeNode root) {
        // depth means root to node ka dostance max vala 
        if(root == null){
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1+ Math.max(left, right);
    }
}
