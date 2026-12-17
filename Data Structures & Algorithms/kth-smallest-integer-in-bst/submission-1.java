/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    int count;
    int ans;
    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        ans = -1;
        DFS(root, k);
        return ans;
    }

    private void DFS(TreeNode root, int k) {
        if(root == null) {
            return;
        }

        DFS(root.left, k);
        count++;
        if(count == k) {
            ans =root.val;
            return;
        }
        DFS(root.right, k);
    }
}
