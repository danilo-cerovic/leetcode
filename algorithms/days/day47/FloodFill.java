package days.day47;

import java.util.Arrays;

/*
 * LeetCode 733 - Flood Fill
 * Difficulty: Easy
 * Approach: Recursive Depth-First Search (DFS)
 *
 * You are given an image represented by an m x n
 * integer matrix, where image[i][j] represents
 * the color of a pixel.
 *
 * You are also given three integers sr, sc, and color.
 *
 * Perform a flood fill starting from image[sr][sc].
 *
 * Change the color of the starting pixel and all
 * connected pixels that have the same original color.
 *
 * Pixels are connected horizontally or vertically.
 * Diagonal connections are not allowed.
 *
 * Return the modified image.
 *
 * Example 1:
 *
 * Input:
 * image = [
 *     [1, 1, 1],
 *     [1, 1, 0],
 *     [1, 0, 1]
 * ]
 * sr = 1, sc = 1, color = 2
 *
 * Output:
 * [
 *     [2, 2, 2],
 *     [2, 2, 0],
 *     [2, 0, 1]
 * ]
 *
 * Example 2:
 *
 * Input:
 * image = [
 *     [0, 0, 0],
 *     [0, 0, 0]
 * ]
 * sr = 0, sc = 0, color = 0
 *
 * Output:
 * [
 *     [0, 0, 0],
 *     [0, 0, 0]
 * ]
 *
 * Constraints:
 * - m == image.length
 * - n == image[i].length
 * - 1 <= m, n <= 50
 * - 0 <= image[i][j], color < 65536
 * - 0 <= sr < m
 * - 0 <= sc < n
 *
 * Implement the solution using recursive DFS.
 */

public class FloodFill {

    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    public static int[][] floodFillDfs(
            int[][] image, int sr, int sc, int color) {

        int originalColor = image[sr][sc];

        if (originalColor == color) {
            return image;
        }

        dfs(image, sr, sc, originalColor, color);

        return image;
    }

    private static void dfs(
            int[][] image, int row, int col,
            int originalColor, int color) {

        if (row < 0 || row >= image.length
                || col < 0 || col >= image[0].length
                || image[row][col] != originalColor) {
            return;
        }

        image[row][col] = color;

        for (int[] direction : DIRECTIONS) {
            int nextRow = row + direction[0];
            int nextCol = col + direction[1];

            dfs(image, nextRow, nextCol, originalColor, color);
        }
    }

    public static void main(String[] args) {

        // Test 1: Single pixel
        test(
                new int[][]{{1}},
                0, 0, 2,
                new int[][]{{2}}
        );

        // Test 2: New color equals original color
        test(
                new int[][]{
                        {1, 1},
                        {1, 1}
                },
                0, 0, 1,
                new int[][]{
                        {1, 1},
                        {1, 1}
                }
        );

        // Test 3: LeetCode example
        test(
                new int[][]{
                        {1, 1, 1},
                        {1, 1, 0},
                        {1, 0, 1}
                },
                1, 1, 2,
                new int[][]{
                        {2, 2, 2},
                        {2, 2, 0},
                        {2, 0, 1}
                }
        );

        // Test 4: All pixels have the same color
        test(
                new int[][]{
                        {1, 1, 1},
                        {1, 1, 1},
                        {1, 1, 1}
                },
                1, 1, 5,
                new int[][]{
                        {5, 5, 5},
                        {5, 5, 5},
                        {5, 5, 5}
                }
        );

        // Test 5: Isolated starting pixel
        test(
                new int[][]{
                        {0, 0, 0},
                        {0, 1, 0},
                        {0, 0, 0}
                },
                1, 1, 2,
                new int[][]{
                        {0, 0, 0},
                        {0, 2, 0},
                        {0, 0, 0}
                }
        );

        // Test 6: Diagonal connections are not allowed
        test(
                new int[][]{
                        {1, 0, 0},
                        {0, 1, 0},
                        {0, 0, 1}
                },
                0, 0, 2,
                new int[][]{
                        {2, 0, 0},
                        {0, 1, 0},
                        {0, 0, 1}
                }
        );

        // Test 7: Single row
        test(
                new int[][]{
                        {1, 1, 0, 1, 1}
                },
                0, 0, 3,
                new int[][]{
                        {3, 3, 0, 1, 1}
                }
        );

        // Test 8: Single column
        test(
                new int[][]{
                        {1},
                        {1},
                        {0},
                        {1}
                },
                0, 0, 4,
                new int[][]{
                        {4},
                        {4},
                        {0},
                        {1}
                }
        );

        // Test 9: Starting from the bottom-right corner
        test(
                new int[][]{
                        {1, 0, 0},
                        {1, 0, 1},
                        {1, 1, 1}
                },
                2, 2, 7,
                new int[][]{
                        {7, 0, 0},
                        {7, 0, 7},
                        {7, 7, 7}
                }
        );

        // Test 10: Filling pixels with original color 0
        test(
                new int[][]{
                        {0, 0, 1},
                        {0, 1, 1},
                        {1, 1, 0}
                },
                0, 0, 9,
                new int[][]{
                        {9, 9, 1},
                        {9, 1, 1},
                        {1, 1, 0}
                }
        );

        // Test 11: Replacing a color with 0
        test(
                new int[][]{
                        {2, 2, 1},
                        {2, 1, 2},
                        {1, 2, 2}
                },
                0, 0, 0,
                new int[][]{
                        {0, 0, 1},
                        {0, 1, 2},
                        {1, 2, 2}
                }
        );

        // Test 12: Alternative path around an obstacle
        test(
                new int[][]{
                        {1, 1, 1},
                        {1, 0, 1},
                        {1, 1, 1}
                },
                0, 0, 8,
                new int[][]{
                        {8, 8, 8},
                        {8, 0, 8},
                        {8, 8, 8}
                }
        );

        // Test 13: Multiple disconnected regions
        test(
                new int[][]{
                        {1, 0, 1, 1},
                        {1, 0, 0, 1},
                        {1, 1, 0, 1}
                },
                0, 0, 2,
                new int[][]{
                        {2, 0, 1, 1},
                        {2, 0, 0, 1},
                        {2, 2, 0, 1}
                }
        );

        // Test 14: Maximum allowed color value
        test(
                new int[][]{
                        {65535, 65535},
                        {0, 65535}
                },
                0, 0, 10,
                new int[][]{
                        {10, 10},
                        {0, 10}
                }
        );

        // Test 15: Maximum matrix dimensions
        int[][] largeImage = new int[50][50];
        int[][] largeExpected = new int[50][50];

        for (int i = 0; i < 50; i++) {
            Arrays.fill(largeImage[i], 1);
            Arrays.fill(largeExpected[i], 2);
        }

        test(largeImage, 25, 25, 2, largeExpected);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(
            int[][] image,
            int sr,
            int sc,
            int color,
            int[][] expected) {

        int[][] actual = floodFillDfs(
                image, sr, sc, color
        );

        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(
                    "Expected: "
                            + Arrays.deepToString(expected)
                            + "\nActual: "
                            + Arrays.deepToString(actual)
            );
        }

        System.out.println("Test passed.");
    }
}