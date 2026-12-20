package days.day44;

import java.util.ArrayDeque;
import java.util.Queue;

public class MinimumDepthOfBinaryTree {

    /*
     * LeetCode 111 - Minimum Depth of Binary Tree
     * Difficulty: Easy
     *
     * Given a binary tree, find its minimum depth.
     *
     * The minimum depth is the number of nodes along
     * the shortest path from the root node down to
     * the nearest leaf node.
     *
     * A leaf is a node with no children.
     *
     * Example 1:
     *
     *         3
     *        / \
     *       9   20
     *          /  \
     *         15   7
     *
     * Output: 2
     *
     * Example 2:
     *
     *       1
     *        \
     *         2
     *          \
     *           3
     *            \
     *             4
     *
     * Output: 4
     *
     * Example 3:
     *
     * Input: root = []
     * Output: 0
     *
     * Constraints:
     * - The number of nodes is in the range [0, 100000].
     * - -1000 <= Node.val <= 1000
     */

    public static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int depth = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode current = queue.remove();
                if (current.left == null && current.right == null) {
                    return depth;
                }

                if (current.left != null) {
                    queue.offer(current.left);
                }

                if (current.right != null) {
                    queue.offer(current.right);
                }
            }

            depth++;
        }

        return 0;
    }

    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, 0);

        // Test 2: Single node
        test(new TreeNode(1), 1);

        // Test 3: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                2
        );

        // Test 4: LeetCode example
        test(
                new TreeNode(3,
                        new TreeNode(9),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(7))),
                2
        );

        // Test 5: Only left child
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        null),
                2
        );

        // Test 6: Only right child
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2)),
                2
        );

        // Test 7: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                3
        );

        // Test 8: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        null),
                                null),
                        null),
                4
        );

        // Test 9: Right-skewed tree
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        null,
                                        new TreeNode(4)))),
                4
        );

        // Test 10: Nearest leaf in the right subtree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4,
                                        new TreeNode(5),
                                        null),
                                null),
                        new TreeNode(3)),
                2
        );

        // Test 11: Nearest leaf in the left subtree
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3,
                                null,
                                new TreeNode(4,
                                        null,
                                        new TreeNode(5)))),
                2
        );

        // Test 12: Negative and duplicate values
        test(
                new TreeNode(-5,
                        new TreeNode(-5,
                                new TreeNode(-10),
                                null),
                        new TreeNode(-5,
                                null,
                                new TreeNode(-10))),
                3
        );

        // Test 13: Sparse tree with uneven leaf depths
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4,
                                        new TreeNode(6),
                                        null),
                                null),
                        new TreeNode(3,
                                null,
                                new TreeNode(5))),
                3
        );

        // Test 14: Large skewed tree
        int skewedSize = 100000;
        TreeNode skewedRoot = new TreeNode(1);
        TreeNode current = skewedRoot;

        for (int i = 1; i < skewedSize; i++) {
            current.right = new TreeNode(1);
            current = current.right;
        }

        test(skewedRoot, 100000);

        // Test 15: Large complete binary tree
        int n = 100000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i % 2001 - 1000);
        }

        for (int i = 0; i < n; i++) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n) {
                nodes[i].left = nodes[left];
            }

            if (right < n) {
                nodes[i].right = nodes[right];
            }
        }

        test(nodes[0], 16);

        System.out.println("All 15 tests passed.");
    }

    private static void test(TreeNode root, int expected) {

        int actual = minDepth(root);

        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected +
                            "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}