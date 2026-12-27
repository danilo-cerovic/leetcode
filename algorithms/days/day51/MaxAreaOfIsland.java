package days.day51;

import java.util.Arrays;

/*
 * LeetCode 695 - Max Area of Island
 *
 * Difficulty: Medium
 * Topics: Matrix, Graph, Depth-First Search
 *
 * You are given an m x n binary matrix grid.
 *
 * An island is a group of 1's (representing land)
 * connected horizontally or vertically.
 *
 * You may assume all four edges of the grid
 * are surrounded by water.
 *
 * The area of an island is the number of cells
 * with a value of 1 in the island.
 *
 * Return the maximum area of an island in grid.
 * If there is no island, return 0.
 *
 * Diagonal connections do not count.
 *
 * Example 1:
 *
 * Input:
 * [
 *   [1,1,0,0],
 *   [1,0,0,1],
 *   [0,0,1,1],
 *   [0,0,1,1]
 * ]
 *
 * Output: 5
 *
 * Explanation:
 * The first island has an area of 3.
 * The second island has an area of 5.
 *
 * Example 2:
 *
 * Input:
 * [
 *   [0,0,0],
 *   [0,0,0]
 * ]
 *
 * Output: 0
 *
 * Constraints:
 * - m == grid.length
 * - n == grid[i].length
 * - 1 <= m, n <= 50
 * - grid[i][j] is either 0 or 1.
 *
 * Goal:
 * Solve the problem using recursive Depth-First Search.
 */

public class MaxAreaOfIsland {

    public static int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    int area = dfs(grid, i, j);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        return maxArea;
    }

    private static int dfs(int[][] grid, int row, int column) {
        if (row < 0 || row >= grid.length || column < 0 || column >= grid[0].length || grid[row][column] == 0) {
            return 0;
        }

        grid[row][column] = 0;

        return 1 + dfs(grid, row + 1, column) +
                dfs(grid, row - 1, column) +
                dfs(grid, row, column + 1) +
                dfs(grid, row, column - 1);
    }

    public static void main(String[] args) {

        // Test 1: Single water cell
        test(new int[][]{
                {0}
        }, 0);

        // Test 2: Single land cell
        test(new int[][]{
                {1}
        }, 1);

        // Test 3: All water
        test(new int[][]{
                {0, 0, 0},
                {0, 0, 0},
                {0, 0, 0}
        }, 0);

        // Test 4: All land
        test(new int[][]{
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        }, 9);

        // Test 5: Two islands of different sizes
        test(new int[][]{
                {1, 1, 0, 0},
                {1, 0, 0, 1},
                {0, 0, 1, 1},
                {0, 0, 1, 1}
        }, 5);

        // Test 6: Three separate islands
        test(new int[][]{
                {1, 1, 0, 0, 0},
                {1, 1, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 1, 1}
        }, 4);

        // Test 7: Diagonal connections do not count
        test(new int[][]{
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        }, 1);

        // Test 8: Single row
        test(new int[][]{
                {1, 1, 0, 1, 1, 1, 0, 1}
        }, 3);

        // Test 9: Single column
        test(new int[][]{
                {1},
                {0},
                {1},
                {1},
                {1},
                {0},
                {1}
        }, 3);

        // Test 10: Checkerboard pattern
        test(new int[][]{
                {1, 0, 1},
                {0, 1, 0},
                {1, 0, 1}
        }, 1);

        // Test 11: Island surrounding water
        test(new int[][]{
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        }, 8);

        // Test 12: Island inside another island
        test(new int[][]{
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 0, 1, 0, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        }, 16);

        // Test 13: Multiple islands of equal maximum area
        test(new int[][]{
                {1, 1, 0, 1, 1},
                {1, 0, 0, 0, 1},
                {0, 0, 0, 0, 0},
                {1, 1, 1, 0, 0}
        }, 3);

        // Test 14: Large connected island
        int[][] largeIsland = new int[30][30];

        for (int[] row : largeIsland) {
            Arrays.fill(row, 1);
        }

        test(largeIsland, 900);

        // Test 15: Maximum-size checkerboard
        int[][] checkerboard = new int[50][50];

        for (int row = 0; row < checkerboard.length; row++) {
            for (int col = 0; col < checkerboard[0].length; col++) {
                checkerboard[row][col] =
                        (row + col) % 2 == 0 ? 1 : 0;
            }
        }

        test(checkerboard, 1);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(int[][] grid, int expected) {
        int actual = maxAreaOfIsland(grid);

        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected + ", Actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}