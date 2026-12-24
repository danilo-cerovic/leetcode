package days.day48;

/*
 * LeetCode 200 - Number of Islands
 * Difficulty: Medium
 * Approach: Breadth-First Search (BFS)
 *
 * Given an m x n 2D binary grid which represents
 * a map of '1's (land) and '0's (water),
 * return the number of islands.
 *
 * An island is surrounded by water and is formed
 * by connecting adjacent lands horizontally
 * or vertically.
 *
 * Diagonal connections are not allowed.
 *
 * You may assume all four edges of the grid
 * are surrounded by water.
 *
 * Example 1:
 *
 * Input:
 * grid = [
 *     ['1','1','1','1','0'],
 *     ['1','1','0','1','0'],
 *     ['1','1','0','0','0'],
 *     ['0','0','0','0','0']
 * ]
 *
 * Output: 1
 *
 * Example 2:
 *
 * Input:
 * grid = [
 *     ['1','1','0','0','0'],
 *     ['1','1','0','0','0'],
 *     ['0','0','1','0','0'],
 *     ['0','0','0','1','1']
 * ]
 *
 * Output: 3
 *
 * Constraints:
 * - m == grid.length
 * - n == grid[i].length
 * - 1 <= m, n <= 300
 * - grid[i][j] is '0' or '1'
 *
 * Implement the solution using iterative BFS.
 */

import java.util.ArrayDeque;
import java.util.Queue;

public class NumberOfIslands {

    private static final int[][] DIRECTIONS = {
            {-1, 0}, // Up
            {1, 0},  // Down
            {0, -1}, // Left
            {0, 1}   // Right
    };

    public static int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islandCount = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == '1') {
                    islandCount++;
                    bfs(grid, row, col);
                }
            }
        }

        return islandCount;
    }

    private static void bfs(char[][] grid, int row, int col) {
        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> queue = new ArrayDeque<>();

        grid[row][col] = '0';
        queue.offer(new int[]{row, col});

        while (!queue.isEmpty()) {
            int[] current = queue.remove();

            for (int[] direction : DIRECTIONS) {
                int nextRow = current[0] + direction[0];
                int nextCol = current[1] + direction[1];

                if (nextRow >= 0 && nextRow < rows
                        && nextCol >= 0 && nextCol < cols
                        && grid[nextRow][nextCol] == '1') {

                    grid[nextRow][nextCol] = '0';
                    queue.offer(new int[]{nextRow, nextCol});
                }
            }
        }
    }

    public static void main(String[] args) {

        // Test 1: Single water cell
        test(
                new char[][]{
                        {'0'}
                },
                0
        );

        // Test 2: Single land cell
        test(
                new char[][]{
                        {'1'}
                },
                1
        );

        // Test 3: All water
        test(
                new char[][]{
                        {'0', '0', '0'},
                        {'0', '0', '0'},
                        {'0', '0', '0'}
                },
                0
        );

        // Test 4: All land
        test(
                new char[][]{
                        {'1', '1', '1'},
                        {'1', '1', '1'},
                        {'1', '1', '1'}
                },
                1
        );

        // Test 5: LeetCode example 1
        test(
                new char[][]{
                        {'1', '1', '1', '1', '0'},
                        {'1', '1', '0', '1', '0'},
                        {'1', '1', '0', '0', '0'},
                        {'0', '0', '0', '0', '0'}
                },
                1
        );

        // Test 6: LeetCode example 2
        test(
                new char[][]{
                        {'1', '1', '0', '0', '0'},
                        {'1', '1', '0', '0', '0'},
                        {'0', '0', '1', '0', '0'},
                        {'0', '0', '0', '1', '1'}
                },
                3
        );

        // Test 7: Diagonal connections are not allowed
        test(
                new char[][]{
                        {'1', '0', '0'},
                        {'0', '1', '0'},
                        {'0', '0', '1'}
                },
                3
        );

        // Test 8: Single row
        test(
                new char[][]{
                        {'1', '1', '0', '1', '0', '1', '1'}
                },
                3
        );

        // Test 9: Single column
        test(
                new char[][]{
                        {'1'},
                        {'0'},
                        {'1'},
                        {'1'},
                        {'0'},
                        {'1'}
                },
                3
        );

        // Test 10: Checkerboard pattern
        test(
                new char[][]{
                        {'1', '0', '1'},
                        {'0', '1', '0'},
                        {'1', '0', '1'}
                },
                5
        );

        // Test 11: Island surrounding water
        test(
                new char[][]{
                        {'1', '1', '1'},
                        {'1', '0', '1'},
                        {'1', '1', '1'}
                },
                1
        );

        // Test 12: Island inside another island
        test(
                new char[][]{
                        {'1', '1', '1', '1', '1'},
                        {'1', '0', '0', '0', '1'},
                        {'1', '0', '1', '0', '1'},
                        {'1', '0', '0', '0', '1'},
                        {'1', '1', '1', '1', '1'}
                },
                2
        );

        // Test 13: Connected through a narrow path
        test(
                new char[][]{
                        {'1', '1', '0', '0'},
                        {'0', '1', '0', '1'},
                        {'0', '1', '1', '1'},
                        {'0', '0', '0', '1'}
                },
                1
        );

        // Test 14: Maximum dimensions - one large island
        char[][] largeIsland = new char[300][300];

        for (int row = 0; row < 300; row++) {
            for (int col = 0; col < 300; col++) {
                largeIsland[row][col] = '1';
            }
        }

        test(largeIsland, 1);

        // Test 15: Maximum dimensions - isolated islands
        char[][] largeCheckerboard = new char[300][300];

        for (int row = 0; row < 300; row++) {
            for (int col = 0; col < 300; col++) {
                largeCheckerboard[row][col] =
                        (row + col) % 2 == 0 ? '1' : '0';
            }
        }

        test(largeCheckerboard, 45000);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(char[][] grid, int expected) {

        int actual = numIslands(grid);

        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected
                            + ", Actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}