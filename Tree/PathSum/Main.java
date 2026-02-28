class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    static void ps(TreeNode node, int target, boolean[] res) {
        if (node != null) {
            // System.out.println("("+node.val+","+target+")");
            target -= node.val;
            if (target == 0 && node.left == null && node.right == null) res[0] = true;
            else {
                ps(node.left, target, res);
                ps(node.right, target, res);
            }
        }
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) return false;
        boolean[] res = {false};
        ps(root, targetSum, res);
        return res[0];
    }
}

public class Main {
    public static void main(String[] args) {
        Solution sol = new Solution();
        TreeNode root = new TreeNode(-2);
        root.left = new TreeNode(-3);
        // root.right = new TreeNode(8);
        // root.right.left = new TreeNode(13);
        // root.right.right = new TreeNode(4);
        // root.right.right.right = new TreeNode(1);
        // root.left.left = new TreeNode(11);
        // root.left.left.left = new TreeNode(7);
        // root.left.left.right = new TreeNode(2);
        boolean res = sol.hasPathSum(root, -5);
        System.out.println(res);
    }
}