package tm.bgb.javaholic.easy;

import lombok.Data;

public class DetermineIfBinaryTreeIsHeightBalanced {

    static void main() {
        var _9 = new TreeNode(9);
        var _15 = new TreeNode(15);
        var _7 = new TreeNode(7);
        var _20 = new TreeNode(20, _15, _7);
        var root = new TreeNode(3, _9, _20);

        System.out.println(isBalanced(root));
    }

    // note: option 1
    // time complexity: O(n)
    // space complexity: O(h)
    static boolean isBalanced(TreeNode root) {
        return countDepth(root) != -1;
    }

    private static int countDepth(TreeNode node) {
        if (node == null) {
            return 0;
        }

        var leftCount = countDepth(node.left);
        if (leftCount == -1) {
            return -1;
        }

        var rightCount = countDepth(node.right);
        if (rightCount == -1) {
            return -1;
        }

        if (Math.abs(leftCount - rightCount) > 1) {
            return -1;
        }

        return 1 + Math.max(leftCount, rightCount);
    }

    @Data
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}