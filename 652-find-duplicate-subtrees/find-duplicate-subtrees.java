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
    Map<String, List<TreeNode>> mp = new HashMap<>();
    List<TreeNode> res = new ArrayList<>();

    String solve(TreeNode root) {
        if (root == null) return "";
        String ans = "";
        ans += String.valueOf(root.val);
        ans += "," + solve(root.left);
        ans += "," + solve(root.right);
        mp.computeIfAbsent(ans, x -> new ArrayList<>()).add(root);
        if (mp.get(ans).size() == 2) res.add(mp.get(ans).get(0));
        return ans;
    }

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        solve(root);
        return res;
    }
}