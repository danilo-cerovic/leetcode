# Day 55 – Shortest Path in Binary Matrix

**LeetCode:** 1091 | **Difficulty:** Medium | **Topic:** Single-source BFS

## Problem

Given an `n × n` binary matrix, find the shortest clear path from `(0, 0)` to `(n - 1, n - 1)`. A cell containing `0` is open; a cell containing `1` is blocked. Movement is allowed in eight directions, including diagonals. Path length counts both endpoints. Return `-1` if no path exists.

Constraints: `1 <= n <= 100`; every input cell is either `0` or `1`.

### Example

```text
Input:  [[0, 1],
         [1, 0]]
Output: 2
```

## Java solution

```java
import java.util.ArrayDeque;
import java.util.Queue;

private static final int[][] DIRECTIONS = {
        {-1, -1}, {-1, 0}, {-1, 1},
        {0, -1},           {0, 1},
        {1, -1},  {1, 0},  {1, 1}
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

                if (nextRow < 0 || nextRow >= rows || nextCol < 0
                        || nextCol >= cols || grid[nextRow][nextCol] != 0) {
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
```

The fields and method belong inside the `ShortestPathInBinaryMatrix` class. The solution modifies the input matrix.

## Approach and correctness

1. Reject blocked endpoints.
2. Mark the starting cell as visited and enqueue it with initial path length 1.
3. Snapshot the queue size before each level. All cells in that level have the same shortest path length.
4. For each cell, return the current distance if it is the destination. Otherwise, discover its valid open neighbors, mark them visited, and enqueue them.
5. Increment distance once after the entire level. If the queue becomes empty without reaching the destination, return -1.

BFS explores an unweighted graph in nondecreasing shortest-path distance. Marking cells on enqueue prevents duplicate discoveries. Therefore the first time the destination is dequeued, its path length is minimal. A 1 × 1 matrix is handled naturally by the endpoint check and the first BFS iteration.

## Complexity

- **Time:** O(n²) worst case (O(m × n) for a rectangular generalization). Each cell is enqueued at most once and at most eight neighbors are checked per processed cell. Blocked endpoints give O(1) best-case time.
- **Auxiliary space:** O(n²) upper bound for the queue. Actual peak usage depends on the BFS frontier; this bound does not imply that all cells are simultaneously queued.
- **Other auxiliary storage:** O(1). The input matrix is reused for visited markers, avoiding a separate visited matrix.

## Key lessons

- Single-source BFS finds shortest paths in unweighted graphs.
- Unlike the previous distance-matrix problems, this implementation stores visited markers rather than distances in cells, so explicit level tracking is useful.
- Increment the path length once per level, not once per cell.
- Mark the starting cell and every discovered neighbor before enqueueing.
- Eight directions instead of four do not change asymptotic time complexity.
- Auxiliary space excludes the existing input and measures additional working memory.
