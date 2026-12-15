// Title: Invert Binary Tree
            // Difficulty: Easy
            // Language: Java
            // Link: https://leetcode.com/problems/invert-binary-tree/

class Solution {
    public TreeNode invertTree(TreeNode root) {
 * }
 */
        if(root == null){
            return null;
        }
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        return root;
        
    }
 *     }
        invertTree(root.left);
        invertTree(root.right);
}
