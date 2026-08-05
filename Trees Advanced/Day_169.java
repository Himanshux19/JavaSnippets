// Day 169 :	Path sum

class Solution {
    public boolean pathSum(TreeNode root, int target, int sum) {
        if (root == null)
            return false;
        sum += root.val;
        if (root.left == null && root.right == null)
            return sum == target;
        return pathSum(root.left, target, sum) || pathSum(root.right, target, sum);
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return pathSum(root, targetSum, 0);
    }
}
