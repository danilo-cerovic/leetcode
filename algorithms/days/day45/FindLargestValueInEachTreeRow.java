package days.day45;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class FindLargestValueInEachTreeRow {

    /*
     * LeetCode 515 - Find Largest Value in Each Tree Row
     * Difficulty: Medium
     *
     * Given the root of a binary tree, return an array
     * containing the largest value in each row of the tree.
     *
     * The values must be returned from top to bottom.
     *
     * Example 1:
     *
     *         1
     *        / \
     *       3   2
     *      / \   \
     *     5   3   9
     *
     * Output: [1, 3, 9]
     *
     * Example 2:
     *
     *         1
     *        / \
     *       2   3
     *
     * Output: [1, 3]
     *
     * Example 3:
     *
     * Input: root = []
     * Output: []
     *
     * Constraints:
     * - The number of nodes is in the range [0, 10000].
     * - -2^31 <= Node.val <= 2^31 - 1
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

    public static List<Integer> largestValues(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int maxValue = Integer.MIN_VALUE;

            for (int i = 0; i < levelSize; i++) {
                TreeNode current = queue.remove();
                maxValue = Math.max(maxValue, current.val);

                if (current.left != null) {
                    queue.offer(current.left);
                }

                if (current.right != null) {
                    queue.offer(current.right);
                }
            }

            result.add(maxValue);
        }

        return result;
    }

    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, List.of());

        // Test 2: Single positive node
        test(
                new TreeNode(5),
                List.of(5)
        );

        // Test 3: Single negative node
        test(
                new TreeNode(-5),
                List.of(-5)
        );

        // Test 4: LeetCode example
        test(
                new TreeNode(1,
                        new TreeNode(3,
                                new TreeNode(5),
                                new TreeNode(3)),
                        new TreeNode(2,
                                null,
                                new TreeNode(9))),
                List.of(1, 3, 9)
        );

        // Test 5: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                List.of(1, 3)
        );

        // Test 6: Only left child
        test(
                new TreeNode(10,
                        new TreeNode(5),
                        null),
                List.of(10, 5)
        );

        // Test 7: Only right child
        test(
                new TreeNode(10,
                        null,
                        new TreeNode(20)),
                List.of(10, 20)
        );

        // Test 8: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                List.of(1, 3, 7)
        );

        // Test 9: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        null),
                                null),
                        null),
                List.of(1, 2, 3, 4)
        );

        // Test 10: Right-skewed tree
        test(
                new TreeNode(4,
                        null,
                        new TreeNode(3,
                                null,
                                new TreeNode(2,
                                        null,
                                        new TreeNode(1)))),
                List.of(4, 3, 2, 1)
        );

        // Test 11: All negative values
        test(
                new TreeNode(-10,
                        new TreeNode(-5,
                                new TreeNode(-20),
                                new TreeNode(-3)),
                        new TreeNode(-8,
                                new TreeNode(-7),
                                new TreeNode(-15))),
                List.of(-10, -5, -3)
        );

        // Test 12: Duplicate values
        test(
                new TreeNode(7,
                        new TreeNode(7,
                                new TreeNode(7),
                                new TreeNode(7)),
                        new TreeNode(7)),
                List.of(7, 7, 7)
        );

        // Test 13: Sparse tree with uneven depths
        test(
                new TreeNode(1,
                        new TreeNode(10,
                                new TreeNode(4,
                                        new TreeNode(6),
                                        null),
                                null),
                        new TreeNode(3,
                                null,
                                new TreeNode(5))),
                List.of(1, 10, 5, 6)
        );

        // Test 14: Integer boundary values
        test(
                new TreeNode(Integer.MIN_VALUE,
                        new TreeNode(Integer.MAX_VALUE,
                                new TreeNode(Integer.MIN_VALUE),
                                null),
                        new TreeNode(Integer.MIN_VALUE,
                                null,
                                new TreeNode(Integer.MIN_VALUE))),
                List.of(
                        Integer.MIN_VALUE,
                        Integer.MAX_VALUE,
                        Integer.MIN_VALUE)
        );

        // Test 15: Large complete binary tree
        int n = 10000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i + 1);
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

        test(
                nodes[0],
                List.of(
                        1,
                        3,
                        7,
                        15,
                        31,
                        63,
                        127,
                        255,
                        511,
                        1023,
                        2047,
                        4095,
                        8191,
                        10000)
        );

        System.out.println("All 15 tests passed.");
    }

    private static void test(
            TreeNode root,
            List<Integer> expected) {

        List<Integer> actual = largestValues(root);

        if (!expected.equals(actual)) {
            throw new AssertionError(
                    "Expected: " + expected +
                            "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}