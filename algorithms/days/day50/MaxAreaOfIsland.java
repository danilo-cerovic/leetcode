package days.day50;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/*
 * LeetCode 695 - Max Area of Island
 *
 * Difficulty: Medium
 * Topics: Matrix, Graph, Breadth-First Search,
 *         Depth-First Search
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
 * Solve the problem using Breadth-First Search (BFS).
 */

public class MaxAreaOfIsland {

    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    public static int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int maxArea = 0;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == 1) {
                    maxArea = Math.max(maxArea, bfs(grid, row, col));
                }
            }
        }

        return maxArea;
    }

    private static int bfs(int[][] grid, int row, int col) {
        int rows = grid.length;
        int cols = grid[0].length;
        int area = 1;

        Queue<int[]> queue = new ArrayDeque<>();

        grid[row][col] = 0;
        queue.offer(new int[]{row, col});

        while (!queue.isEmpty()) {
            int[] current = queue.remove();

            for (int[] direction : DIRECTIONS) {
                int nextRow = current[0] + direction[0];
                int nextCol = current[1] + direction[1];

                if (nextRow >= 0 && nextRow < rows
                        && nextCol >= 0 && nextCol < cols
                        && grid[nextRow][nextCol] == 1) {

                    grid[nextRow][nextCol] = 0;
                    queue.offer(new int[]{nextRow, nextCol});
                    area++;
                }
            }
        }

        return area;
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

        // Test 14: Maximum-size connected island
        int[][] largeIsland = new int[50][50];

        for (int[] row : largeIsland) {
            Arrays.fill(row, 1);
        }

        test(largeIsland, 2500);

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