# Day 53 – 01 Matrix

## Problem

[LeetCode 542 – 01 Matrix](https://leetcode.com/problems/01-matrix/) — Medium

Given a binary matrix, return the distance of each cell to its nearest zero. Adjacent cells share an edge, and each move costs one unit. At least one zero exists.

Example:

```text
Input:       Output:
0 0 0        0 0 0
0 1 0        0 1 0
1 1 1        1 2 1
```

## Approach – Multi-source BFS

1. Traverse the matrix, enqueue every zero, and replace every original one with `-1` to mark it as unvisited.
2. Remove a cell from the queue and inspect its four neighbors.
3. Skip out-of-bounds and already visited cells.
4. Assign each unvisited neighbor the current cell's distance plus one, then enqueue it.
5. Continue until the queue is empty.

## Java implementation

```java
private static final int[][] DIRECTIONS = {
    {-1, 0}, {1, 0}, {0, -1}, {0, 1}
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
                    || mat[nextRow][nextCol] >= 0) {
                continue;
            }

            mat[nextRow][nextCol] = mat[currentRow][currentCol] + 1;
            queue.offer(new int[]{nextRow, nextCol});
        }
    }

    return mat;
}
```

Required imports: `java.util.Queue` and `java.util.ArrayDeque`.

## Why it works

All zeros enter the queue before any other cell. FIFO ordering ensures that cells are processed in nondecreasing order of distance from the nearest zero. The first discovery of an unvisited cell therefore establishes its shortest distance. Marking it before enqueueing prevents duplicate processing.

Newly discovered cells become sources for further expansion, allowing BFS to reach distant cells:

```text
0 -1 -1 -1 -1
0  1 -1 -1 -1
0  1  2 -1 -1
0  1  2  3 -1
0  1  2  3  4
```

## Complexity

- Time: O(m × n). Initialization visits every cell, and BFS processes each cell once, checking at most four neighbors.
- Auxiliary space: O(m × n) in the worst case, because the queue may initially contain every cell when the matrix consists entirely of zeros.
- The input matrix is modified in place; no separate distance or visited matrix is required.

## Key lessons

- Multi-source BFS finds shortest distances from multiple sources simultaneously in an unweighted graph.
- Unlike the Rotting Oranges implementation from Day 52, explicit level-size tracking is unnecessary here: each cell stores its own distance.
- Use `-1` to distinguish unvisited cells from valid distances, including distance one.
- Skip every nonnegative neighbor, not just zeros and ones.
- Mark cells on enqueue, not dequeue.