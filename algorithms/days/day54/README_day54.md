# Day 54 – Walls and Gates

## Problem

**LeetCode 286 | Medium | Multi-source BFS**

Given an `m x n` matrix containing walls (`-1`), gates (`0`), and empty rooms (`Integer.MAX_VALUE`, or `INF`), fill each empty room with its shortest distance to the nearest gate. Movement is allowed in four orthogonal directions. Unreachable rooms remain `INF`. Modify the matrix in-place.

### Example

```text
Input:                  Output:
INF -1   0 INF          3 -1  0  1
INF INF INF -1          2  2  1 -1
INF -1  INF -1          1 -1  2 -1
0   -1  INF INF         0 -1  3  4
```

## Solution – Multi-source BFS

1. Scan the matrix and enqueue every gate.
2. Remove the next cell from the queue and inspect its four neighbors.
3. Skip out-of-bounds cells and cells whose value is not `INF`.
4. Assign each unvisited neighbor the current distance plus one, then enqueue it.
5. Continue until the queue is empty.

All gates start at distance zero. FIFO ordering ensures that cells are discovered in nondecreasing distance order, so the first assigned distance is the shortest distance to any gate.

## Java Implementation

```java
import java.util.ArrayDeque;
import java.util.Queue;

public class WallsAndGates {
    private static final int INF = Integer.MAX_VALUE;
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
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

                if (nextRow < 0 || nextRow >= rows
                        || nextCol < 0 || nextCol >= cols
                        || rooms[nextRow][nextCol] != INF) {
                    continue;
                }

                rooms[nextRow][nextCol] = rooms[currentRow][currentCol] + 1;
                queue.offer(new int[]{nextRow, nextCol});
            }
        }
    }
}
```

The original solution used `< INF` instead of `!= INF`. Both conditions are equivalent for this problem; the latter explicitly checks whether a room is unvisited.

## Complexity Analysis

| Metric | Complexity |
|---|---|
| Time | O(m × n) |
| Auxiliary space | O(m × n) |

The initial scan visits every cell. BFS enqueues each reachable cell at most once and checks four neighbors per processed cell. The queue can contain all `m × n` cells simultaneously if every cell is a gate. No separate visited matrix is required.

## Key Lessons

- Multi-source BFS computes the shortest distance to the nearest source in an unweighted graph.
- `INF` already serves as an unvisited marker, unlike Day 53 (01 Matrix), where a separate sentinel value had to be introduced.
- Mark cells before enqueueing them to avoid duplicate processing.
- Explicit level tracking (`levelSize`) is unnecessary when distances are stored directly in the matrix.
- Walls and unreachable rooms remain unchanged.
- An empty initial queue naturally handles matrices without gates.
