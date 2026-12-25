package days.day49;

import java.util.Arrays;

/*
 * LeetCode 200 - Number of Islands
 *
 * Difficulty: Medium
 * Topics: Matrix, Graph, Depth-First Search
 *
 * Given an m x n 2D binary grid which represents a map
 * of '1's (land) and '0's (water), return the number
 * of islands.
 *
 * An island is surrounded by water and is formed by
 * connecting adjacent lands horizontally or vertically.
 *
 * Diagonal connections do not count.
 *
 * You may assume all four edges of the grid are
 * surrounded by water.
 *
 * Example 1:
 *
 * Input:
 * [
 *   ['1','1','1','1','0'],
 *   ['1','1','0','1','0'],
 *   ['1','1','0','0','0'],
 *   ['0','0','0','0','0']
 * ]
 *
 * Output: 1
 *
 * Example 2:
 *
 * Input:
 * [
 *   ['1','1','0','0','0'],
 *   ['1','1','0','0','0'],
 *   ['0','0','1','0','0'],
 *   ['0','0','0','1','1']
 * ]
 *
 * Output: 3
 *
 * Constraints:
 * - m == grid.length
 * - n == grid[i].length
 * - 1 <= m, n <= 300
 * - grid[i][j] is '0' or '1'.
 *
 * Goal:
 * Solve the problem using recursive Depth-First Search.
 */

public class NumberOfIslands {

    public static int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islandCount = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == '1') {
                    dfs(grid, row, col);
                    islandCount++;
                }
            }
        }

        return islandCount;
    }

    private static void dfs(char[][] grid, int row, int col) {
        if (row < 0 || row >= grid.length
                || col < 0 || col >= grid[0].length
                || grid[row][col] == '0') {
            return;
        }

        grid[row][col] = '0';

        dfs(grid, row - 1, col);
        dfs(grid, row + 1, col);
        dfs(grid, row, col - 1);
        dfs(grid, row, col + 1);
    }

    public static void main(String[] args) {

        // Test 1: Single water cell
        test(new char[][]{
                {'0'}
        }, 0);

        // Test 2: Single land cell
        test(new char[][]{
                {'1'}
        }, 1);

        // Test 3: All water
        test(new char[][]{
                {'0', '0', '0'},
                {'0', '0', '0'},
                {'0', '0', '0'}
        }, 0);

        // Test 4: All land
        test(new char[][]{
                {'1', '1', '1'},
                {'1', '1', '1'},
                {'1', '1', '1'}
        }, 1);

        // Test 5: LeetCode example 1
        test(new char[][]{
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        }, 1);

        // Test 6: LeetCode example 2
        test(new char[][]{
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        }, 3);

        // Test 7: Diagonal islands
        test(new char[][]{
                {'1', '0', '0'},
                {'0', '1', '0'},
                {'0', '0', '1'}
        }, 3);

        // Test 8: Single row
        test(new char[][]{
                {'1', '1', '0', '1', '0', '1', '1'}
        }, 3);

        // Test 9: Single column
        test(new char[][]{
                {'1'},
                {'0'},
                {'1'},
                {'1'},
                {'0'},
                {'1'}
        }, 3);

        // Test 10: Checkerboard pattern
        test(new char[][]{
                {'1', '0', '1'},
                {'0', '1', '0'},
                {'1', '0', '1'}
        }, 5);

        // Test 11: Island surrounding water
        test(new char[][]{
                {'1', '1', '1'},
                {'1', '0', '1'},
                {'1', '1', '1'}
        }, 1);

        // Test 12: Island inside another island
        test(new char[][]{
                {'1', '1', '1', '1', '1'},
                {'1', '0', '0', '0', '1'},
                {'1', '0', '1', '0', '1'},
                {'1', '0', '0', '0', '1'},
                {'1', '1', '1', '1', '1'}
        }, 2);

        // Test 13: Irregular connected island
        test(new char[][]{
                {'1', '1', '0', '0'},
                {'0', '1', '0', '1'},
                {'0', '1', '1', '1'},
                {'0', '0', '0', '1'}
        }, 1);

        // Test 14: Large connected island
        char[][] largeIsland = new char[30][30];

        for (char[] row : largeIsland) {
            Arrays.fill(row, '1');
        }

        test(largeIsland, 1);

        // Test 15: Maximum-size checkerboard
        char[][] checkerboard = new char[300][300];

        for (int row = 0; row < checkerboard.length; row++) {
            for (int col = 0; col < checkerboard[0].length; col++) {
                checkerboard[row][col] =
                        (row + col) % 2 == 0 ? '1' : '0';
            }
        }

        test(checkerboard, 45000);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(char[][] grid, int expected) {
        int actual = numIslands(grid);

        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected + ", Actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}