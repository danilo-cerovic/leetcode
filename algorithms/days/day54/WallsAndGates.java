package days.day54;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class WallsAndGates {

    /*
     * LeetCode 286 - Walls and Gates
     * Difficulty: Medium
     *
     * Given an m x n matrix rooms initialized with
     * three possible values:
     *
     * -1  - A wall or an obstacle.
     *  0  - A gate.
     * INF - An empty room (Integer.MAX_VALUE).
     *
     * Fill each empty room with the distance to its
     * nearest gate.
     *
     * If it is impossible to reach a gate, the room
     * should remain INF.
     *
     * Movement is allowed in four directions:
     * up, down, left and right.
     *
     * Modify the matrix in-place.
     *
     * Example:
     *
     * Input:
     * [
     *   [INF, -1,   0, INF],
     *   [INF, INF, INF, -1],
     *   [INF, -1, INF,  -1],
     *   [0,   -1, INF, INF]
     * ]
     *
     * Output:
     * [
     *   [3, -1, 0,  1],
     *   [2,  2, 1, -1],
     *   [1, -1, 2, -1],
     *   [0, -1, 3,  4]
     * ]
     *
     * Constraints:
     * - m == rooms.length
     * - n == rooms[i].length
     * - 1 <= m, n <= 250
     * - rooms[i][j] is -1, 0 or INF.
     */

    private static final int INF = Integer.MAX_VALUE;

    private static final int[][] DIRECTIONS = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
    };

    public static void wallsAndGates(int[][] rooms) {
        int rows = rooms.length;
        int cols = rooms[0].length;

        Queue<int[]> queue = new ArrayDeque<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (rooms[row][col] == 0) {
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

                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols || rooms[nextRow][nextCol] != INF) {
                    continue;
                }

                rooms[nextRow][nextCol] = rooms[currentRow][currentCol] + 1;

                queue.offer(new int[]{nextRow, nextCol});
            }
        }
    }

    public static void main(String[] args) {

        // Test 1: Single gate
        test(
                new int[][]{{0}},
                new int[][]{{0}}
        );

        // Test 2: Single empty room
        test(
                new int[][]{{INF}},
                new int[][]{{INF}}
        );

        // Test 3: Single wall
        test(
                new int[][]{{-1}},
                new int[][]{{-1}}
        );

        // Test 4: No gates
        test(
                new int[][]{
                        {INF, INF},
                        {INF, INF}
                },
                new int[][]{
                        {INF, INF},
                        {INF, INF}
                }
        );

        // Test 5: All gates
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

        // Test 6: Single row
        test(
                new int[][]{
                        {0, INF, INF, INF, INF}
                },
                new int[][]{
                        {0, 1, 2, 3, 4}
                }
        );

        // Test 7: Single column
        test(
                new int[][]{
                        {INF},
                        {INF},
                        {0},
                        {INF},
                        {INF}
                },
                new int[][]{
                        {2},
                        {1},
                        {0},
                        {1},
                        {2}
                }
        );

        // Test 8: Multiple gates
        test(
                new int[][]{
                        {0, INF, INF, INF, 0}
                },
                new int[][]{
                        {0, 1, 2, 1, 0}
                }
        );

        // Test 9: Unreachable rooms
        test(
                new int[][]{
                        {0, -1, INF},
                        {INF, -1, INF},
                        {INF, -1, INF}
                },
                new int[][]{
                        {0, -1, INF},
                        {1, -1, INF},
                        {2, -1, INF}
                }
        );

        // Test 10: Gate surrounded by walls
        test(
                new int[][]{
                        {INF, -1, INF},
                        {-1, 0, -1},
                        {INF, -1, INF}
                },
                new int[][]{
                        {INF, -1, INF},
                        {-1, 0, -1},
                        {INF, -1, INF}
                }
        );

        // Test 11: Standard LeetCode example
        test(
                new int[][]{
                        {INF, -1, 0, INF},
                        {INF, INF, INF, -1},
                        {INF, -1, INF, -1},
                        {0, -1, INF, INF}
                },
                new int[][]{
                        {3, -1, 0, 1},
                        {2, 2, 1, -1},
                        {1, -1, 2, -1},
                        {0, -1, 3, 4}
                }
        );

        // Test 12: Path around obstacles
        test(
                new int[][]{
                        {0, -1, INF},
                        {INF, -1, INF},
                        {INF, INF, INF}
                },
                new int[][]{
                        {0, -1, 6},
                        {1, -1, 5},
                        {2, 3, 4}
                }
        );

        // Test 13: Multiple gates and obstacles
        test(
                new int[][]{
                        {0, INF, -1, 0},
                        {INF, INF, -1, INF},
                        {INF, INF, INF, INF}
                },
                new int[][]{
                        {0, 1, -1, 0},
                        {1, 2, -1, 1},
                        {2, 3, 3, 2}
                }
        );

        // Test 14: Large matrix with one gate
        int[][] largeMatrix = new int[250][250];
        int[][] largeExpected = new int[250][250];

        for (int row = 0; row < 250; row++) {
            Arrays.fill(largeMatrix[row], INF);

            for (int col = 0; col < 250; col++) {
                largeExpected[row][col] = row + col;
            }
        }

        largeMatrix[0][0] = 0;

        test(largeMatrix, largeExpected);

        // Test 15: Large matrix with four gates
        int size = 250;

        int[][] multipleGates = new int[size][size];
        int[][] multipleExpected = new int[size][size];

        for (int row = 0; row < size; row++) {
            Arrays.fill(multipleGates[row], INF);

            for (int col = 0; col < size; col++) {
                int topLeft = row + col;
                int topRight = row + size - 1 - col;
                int bottomLeft = size - 1 - row + col;
                int bottomRight =
                        size - 1 - row + size - 1 - col;

                multipleExpected[row][col] = Math.min(
                        Math.min(topLeft, topRight),
                        Math.min(bottomLeft, bottomRight)
                );
            }
        }

        multipleGates[0][0] = 0;
        multipleGates[0][size - 1] = 0;
        multipleGates[size - 1][0] = 0;
        multipleGates[size - 1][size - 1] = 0;

        test(multipleGates, multipleExpected);

        System.out.println("All 15 test cases passed!");
    }

    private static void test(int[][] rooms, int[][] expected) {
        wallsAndGates(rooms);

        if (!Arrays.deepEquals(expected, rooms)) {
            throw new AssertionError(
                    "Expected: " + Arrays.deepToString(expected)
                            + ", Actual: " + Arrays.deepToString(rooms)
            );
        }

        System.out.println("Test passed.");
    }
}