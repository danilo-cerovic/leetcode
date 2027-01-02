package days.day55;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class ShortestPathInBinaryMatrix {

    /*
     * LeetCode 1091 - Shortest Path in Binary Matrix
     * Difficulty: Medium
     *
     * Given an n x n binary matrix grid, return the length
     * of the shortest clear path from the top-left cell
     * (0, 0) to the bottom-right cell (n - 1, n - 1).
     *
     * If there is no clear path, return -1.
     *
     * A clear path satisfies the following conditions:
     *
     * - All cells along the path have a value of 0.
     * - Consecutive cells are connected in one of eight
     *   directions, including diagonals.
     *
     * The length of a clear path is the number of visited
     * cells, including the starting and ending cells.
     *
     * Example 1:
     *
     * Input:
     * [
     *   [0, 1],
     *   [1, 0]
     * ]
     *
     * Output: 2
     *
     * Example 2:
     *
     * Input:
     * [
     *   [0, 0, 0],
     *   [1, 1, 0],
     *   [1, 1, 0]
     * ]
     *
     * Output: 4
     *
     * Example 3:
     *
     * Input:
     * [
     *   [1, 0, 0],
     *   [1, 1, 0],
     *   [1, 1, 0]
     * ]
     *
     * Output: -1
     *
     * Constraints:
     * - n == grid.length
     * - n == grid[i].length
     * - 1 <= n <= 100
     * - grid[i][j] is 0 or 1.
     */

    private static final int[][] DIRECTIONS = new int[][]{
            {-1, -1},
            {-1, 0},
            {-1, 1},
            {0, -1},
            {0, 1},
            {1, -1},
            {1, 0},
            {1, 1}
    };

    public static int shortestPathBinaryMatrix(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (grid[0][0] == 1 || grid[rows - 1][cols - 1] == 1) {
            return -1;
        }

        Queue<int[]> queue = new ArrayDeque<>();
        grid[0][0] = -1;
        queue.offer(new int[]{0, 0});

        int distance = 1;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] current = queue.remove();
                int currentRow = current[0];
                int currentCol = current[1];

                if (currentRow == rows - 1 && currentCol == cols - 1) {
                    return distance;
                }

                for (int[] d : DIRECTIONS) {
                    int nextRow = currentRow + d[0];
                    int nextCol = currentCol + d[1];

                    if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols || grid[nextRow][nextCol] != 0) {
                        continue;
                    }

                    grid[nextRow][nextCol] = -1;
                    queue.offer(new int[]{nextRow, nextCol});
                }
            }

            distance++;
        }

        return -1;
    }

    public static void main(String[] args) {

        // Test 1: Single open cell
        test(
                new int[][]{{0}},
                1
        );

        // Test 2: Single blocked cell
        test(
                new int[][]{{1}},
                -1
        );

        // Test 3: Diagonal movement
        test(
                new int[][]{
                        {0, 1},
                        {1, 0}
                },
                2
        );

        // Test 4: Standard LeetCode example
        test(
                new int[][]{
                        {0, 0, 0},
                        {1, 1, 0},
                        {1, 1, 0}
                },
                4
        );

        // Test 5: Blocked starting cell
        test(
                new int[][]{
                        {1, 0, 0},
                        {1, 1, 0},
                        {1, 1, 0}
                },
                -1
        );

        // Test 6: Blocked ending cell
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 0, 0},
                        {0, 0, 1}
                },
                -1
        );

        // Test 7: All cells are open
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 0, 0},
                        {0, 0, 0}
                },
                3
        );

        // Test 8: All cells are blocked
        test(
                new int[][]{
                        {1, 1, 1},
                        {1, 1, 1},
                        {1, 1, 1}
                },
                -1
        );

        // Test 9: Starting cell is isolated
        test(
                new int[][]{
                        {0, 1, 0},
                        {1, 1, 0},
                        {0, 0, 0}
                },
                -1
        );

        // Test 10: Ending cell is isolated
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 1},
                        {0, 1, 0}
                },
                -1
        );

        // Test 11: Only diagonal path is available
        test(
                new int[][]{
                        {0, 1, 1, 1},
                        {1, 0, 1, 1},
                        {1, 1, 0, 1},
                        {1, 1, 1, 0}
                },
                4
        );

        // Test 12: Path around a central obstacle
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 0},
                        {0, 0, 0}
                },
                4
        );

        // Test 13: Multiple obstacles
        test(
                new int[][]{
                        {0, 0, 0, 0},
                        {0, 0, 1, 0},
                        {0, 1, 0, 0},
                        {0, 0, 0, 0}
                },
                4
        );

        // Test 14: Large open matrix
        int[][] largeGrid = new int[100][100];

        test(largeGrid, 100);

        // Test 15: Large matrix with an impassable wall
        int[][] blockedGrid = new int[100][100];

        Arrays.fill(blockedGrid[50], 1);

        test(blockedGrid, -1);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(int[][] grid, int expected) {
        int actual = shortestPathBinaryMatrix(grid);

        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected
                            + ", Actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}