package days.day53;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/*
 * LeetCode 542 - 01 Matrix
 *
 * Difficulty: Medium
 * Topics: Array, Matrix, Breadth-First Search
 *
 * Given an m x n binary matrix mat, return a matrix
 * containing the distance of each cell to the
 * nearest cell containing 0.
 *
 * The distance between two adjacent cells is 1.
 *
 * You can move in four directions:
 * up, down, left, and right.
 *
 * Diagonal movement is not allowed.
 *
 * Example 1:
 *
 * Input:
 * [
 *   [0,0,0],
 *   [0,1,0],
 *   [0,0,0]
 * ]
 *
 * Output:
 * [
 *   [0,0,0],
 *   [0,1,0],
 *   [0,0,0]
 * ]
 *
 * Example 2:
 *
 * Input:
 * [
 *   [0,0,0],
 *   [0,1,0],
 *   [1,1,1]
 * ]
 *
 * Output:
 * [
 *   [0,0,0],
 *   [0,1,0],
 *   [1,2,1]
 * ]
 *
 * Constraints:
 * - m == mat.length
 * - n == mat[i].length
 * - 1 <= m, n <= 10^4
 * - 1 <= m * n <= 10^4
 * - mat[i][j] is either 0 or 1.
 * - There is at least one 0 in the matrix.
 */

public class ZeroOneMatrix {

    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    public static int[][] updateMatrix(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        Queue<int[]> queue = new ArrayDeque<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (mat[row][col] == 1) {
                    mat[row][col] = -1;
                } else {
                    queue.offer(new int[]{row, col});
                }
            }
        }

        while (!queue.isEmpty()) {
            int[] current = queue.remove();
            int currentRow = current[0];
            int currentCol = current[1];

            for (int[] direction : DIRECTIONS) {
                int nextRow = currentRow + direction[0];
                int nextCol = currentCol + direction[1];

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols
                        || mat[nextRow][nextCol] != -1) {
                    continue;
                }

                mat[nextRow][nextCol] = mat[currentRow][currentCol] + 1;

                queue.offer(new int[]{nextRow, nextCol});
            }
        }

        return mat;
    }

    public static void main(String[] args) {

        // Test 1: Single zero
        test(
                new int[][]{{0}},
                new int[][]{{0}}
        );

        // Test 2: All zeros
        test(
                new int[][]{
                        {0, 0},
                        {0, 0}
                },
                new int[][]{
                        {0, 0},
                        {0, 0}
                }
        );

        // Test 3: Single one surrounded by zeros
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 0},
                        {0, 0, 0}
                },
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 0},
                        {0, 0, 0}
                }
        );

        // Test 4: Standard example
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 0},
                        {1, 1, 1}
                },
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 0},
                        {1, 2, 1}
                }
        );

        // Test 5: Single row
        test(
                new int[][]{
                        {0, 1, 1, 1, 1}
                },
                new int[][]{
                        {0, 1, 2, 3, 4}
                }
        );

        // Test 6: Single column
        test(
                new int[][]{
                        {1},
                        {1},
                        {0},
                        {1},
                        {1}
                },
                new int[][]{
                        {2},
                        {1},
                        {0},
                        {1},
                        {2}
                }
        );

        // Test 7: Zero in the top-left corner
        test(
                new int[][]{
                        {0, 1, 1},
                        {1, 1, 1},
                        {1, 1, 1}
                },
                new int[][]{
                        {0, 1, 2},
                        {1, 2, 3},
                        {2, 3, 4}
                }
        );

        // Test 8: Zero in the bottom-right corner
        test(
                new int[][]{
                        {1, 1, 1},
                        {1, 1, 1},
                        {1, 1, 0}
                },
                new int[][]{
                        {4, 3, 2},
                        {3, 2, 1},
                        {2, 1, 0}
                }
        );

        // Test 9: Multiple zeros in a single row
        test(
                new int[][]{
                        {0, 1, 1, 1, 0}
                },
                new int[][]{
                        {0, 1, 2, 1, 0}
                }
        );

        // Test 10: Zero in the center
        test(
                new int[][]{
                        {1, 1, 1},
                        {1, 0, 1},
                        {1, 1, 1}
                },
                new int[][]{
                        {2, 1, 2},
                        {1, 0, 1},
                        {2, 1, 2}
                }
        );

        // Test 11: Checkerboard pattern
        test(
                new int[][]{
                        {0, 1, 0},
                        {1, 0, 1},
                        {0, 1, 0}
                },
                new int[][]{
                        {0, 1, 0},
                        {1, 0, 1},
                        {0, 1, 0}
                }
        );

        // Test 12: Rectangular matrix
        test(
                new int[][]{
                        {0, 1, 1, 1},
                        {1, 1, 1, 0}
                },
                new int[][]{
                        {0, 1, 2, 1},
                        {1, 2, 1, 0}
                }
        );

        // Test 13: Zeros in all four corners
        test(
                new int[][]{
                        {0, 1, 1, 1, 0},
                        {1, 1, 1, 1, 1},
                        {1, 1, 1, 1, 1},
                        {1, 1, 1, 1, 1},
                        {0, 1, 1, 1, 0}
                },
                new int[][]{
                        {0, 1, 2, 1, 0},
                        {1, 2, 3, 2, 1},
                        {2, 3, 4, 3, 2},
                        {1, 2, 3, 2, 1},
                        {0, 1, 2, 1, 0}
                }
        );

        // Test 14: Maximum-size square matrix
        int[][] largeMatrix = new int[100][100];
        int[][] expectedLarge = new int[100][100];

        for (int row = 0; row < 100; row++) {
            Arrays.fill(largeMatrix[row], 1);

            for (int col = 0; col < 100; col++) {
                expectedLarge[row][col] = row + col;
            }
        }

        largeMatrix[0][0] = 0;

        test(largeMatrix, expectedLarge);

        // Test 15: Maximum-length single row
        int[][] longMatrix = new int[1][10000];
        int[][] expectedLong = new int[1][10000];

        Arrays.fill(longMatrix[0], 1);

        longMatrix[0][0] = 0;

        for (int col = 0; col < 10000; col++) {
            expectedLong[0][col] = col;
        }

        test(longMatrix, expectedLong);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(int[][] mat, int[][] expected) {
        int[][] actual = updateMatrix(mat);

        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(
                    "Expected: " + Arrays.deepToString(expected)
                            + ", Actual: " + Arrays.deepToString(actual)
            );
        }

        System.out.println("Test passed.");
    }
}