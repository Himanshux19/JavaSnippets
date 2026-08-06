// Day 168 : Build tree

class Solution {
    private int preIndex = 0;
    public TreeNode constructTree(int[] pre, int[] in, int is, int ie) {
        if (is > ie)
            return null;
        TreeNode root = new TreeNode(pre[preIndex++]);
        int inIndex = 0;
        for (int i = is; i <= ie; i++) {
            if (root.val == in[i]) {
                inIndex = i;
                break;
            }
        }
        root.left = constructTree(pre, in, is, inIndex - 1);
        root.right = constructTree(pre, in, inIndex + 1, ie);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int ie = inorder.length - 1;
        int is = 0;
        TreeNode root = constructTree(preorder, inorder, is, ie);
        return root;
    }
}
