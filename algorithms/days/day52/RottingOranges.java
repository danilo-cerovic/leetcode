package days.day52;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/*
 * LeetCode 994 - Rotting Oranges
 *
 * Difficulty: Medium
 * Topics: Matrix, Graph, Breadth-First Search
 *
 * You are given an m x n grid where each cell
 * can have one of three values:
 *
 * 0 - an empty cell
 * 1 - a fresh orange
 * 2 - a rotten orange
 *
 * Every minute, any fresh orange that is
 * 4-directionally adjacent to a rotten orange
 * becomes rotten.
 *
 * Return the minimum number of minutes that
 * must elapse until no cell has a fresh orange.
 *
 * If this is impossible, return -1.
 *
 * Example 1:
 *
 * Input:
 * [
 *   [2,1,1],
 *   [1,1,0],
 *   [0,1,1]
 * ]
 *
 * Output: 4
 *
 * Example 2:
 *
 * Input:
 * [
 *   [2,1,1],
 *   [0,1,1],
 *   [1,0,1]
 * ]
 *
 * Output: -1
 *
 * Explanation:
 * The fresh orange in the bottom-left corner
 * can never become rotten.
 *
 * Example 3:
 *
 * Input: [[0,2]]
 * Output: 0
 *
 * Explanation:
 * There are no fresh oranges initially.
 *
 * Constraints:
 * - m == grid.length
 * - n == grid[i].length
 * - 1 <= m, n <= 10
 * - grid[i][j] is 0, 1, or 2.
 */

public class RottingOranges {

    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    public static int orangesRotting(int[][] grid) {
        int minutes = 0;
        int freshCount = 0;
        Queue<int[]> queue = new ArrayDeque<>();

        int rows = grid.length;
        int cols = grid[0].length;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == 2) {
                    queue.offer(new int[]{row, col});
                } else if (grid[row][col] == 1) {
                    freshCount++;
                }
            }
        }

        while (!queue.isEmpty() && freshCount > 0) {
            minutes++;

            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                int[] current = queue.remove();
                int currentRow = current[0];
                int currentCol = current[1];

                for (int[] direction : DIRECTIONS) {
                    int nextRow = currentRow + direction[0];
                    int nextCol = currentCol + direction[1];

                    if (nextRow < 0 || nextRow >= rows
                            || nextCol < 0 || nextCol >= cols
                            || grid[nextRow][nextCol] != 1) {
                        continue;
                    }

                    grid[nextRow][nextCol] = 2;
                    freshCount--;
                    queue.offer(new int[]{nextRow, nextCol});
                }
            }
        }

        return freshCount == 0 ? minutes : -1;
    }

    public static void main(String[] args) {

        // Test 1: Standard example
        test(new int[][]{
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        }, 4);

        // Test 2: Unreachable fresh orange
        test(new int[][]{
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}
        }, -1);

        // Test 3: No fresh oranges
        test(new int[][]{
                {0, 2}
        }, 0);

        // Test 4: Single empty cell
        test(new int[][]{
                {0}
        }, 0);

        // Test 5: Single fresh orange
        test(new int[][]{
                {1}
        }, -1);

        // Test 6: Single rotten orange
        test(new int[][]{
                {2}
        }, 0);

        // Test 7: All oranges are fresh
        test(new int[][]{
                {1, 1},
                {1, 1}
        }, -1);

        // Test 8: All oranges are rotten
        test(new int[][]{
                {2, 2},
                {2, 2}
        }, 0);

        // Test 9: Single row
        test(new int[][]{
                {2, 1, 1, 1, 1}
        }, 4);

        // Test 10: Single column
        test(new int[][]{
                {2},
                {1},
                {1},
                {1}
        }, 3);

        // Test 11: Two initial rotten oranges
        test(new int[][]{
                {2, 1, 1, 1, 2}
        }, 2);

        // Test 12: Empty cell blocks the spread
        test(new int[][]{
                {2, 1, 0, 1}
        }, -1);

        // Test 13: Multiple rotten oranges
        test(new int[][]{
                {2, 1, 2},
                {1, 1, 1},
                {2, 1, 2}
        }, 2);

        // Test 14: Rotten orange in the center
        test(new int[][]{
                {1, 1, 1},
                {1, 2, 1},
                {1, 1, 1}
        }, 2);

        // Test 15: Maximum-size grid
        int[][] largeGrid = new int[10][10];

        for (int[] row : largeGrid) {
            Arrays.fill(row, 1);
        }

        largeGrid[0][0] = 2;

        test(largeGrid, 18);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(int[][] grid, int expected) {
        int actual = orangesRotting(grid);

        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected +
                            ", Actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}