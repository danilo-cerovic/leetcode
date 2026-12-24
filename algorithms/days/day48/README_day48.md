# Day 48 - Number of Islands (BFS)

**LeetCode 200 | Medium | Matrix Traversal | Connected Components**

## Problem

Given an `m x n` character matrix containing `'1'` (land) and `'0'` (water), return the number of islands. Land cells belong to the same island when connected horizontally or vertically. Diagonal connections do not count.

Constraints: `1 <= m, n <= 300`.

## Approach

1. Scan the entire matrix using two nested loops.
2. When an unvisited land cell is found, increment the island counter and start BFS.
3. Mark each discovered land cell as water before adding it to the queue.
4. Explore all four valid neighboring positions until the queue is empty.
5. Continue scanning for undiscovered islands.

Each BFS call processes exactly one connected component. The input matrix is modified in place, so no separate visited matrix is required.

## Final Java Solution

```java
package days.day48;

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
}
```

## Complexity Analysis

- **Time: O(m × n).** The outer loops inspect every cell. Across all BFS calls, each land cell is enqueued and processed at most once, with four constant-time neighbor checks. The costs add rather than multiply: O(mn + mn) = O(mn).
- **Auxiliary space: O(m × n)** as a worst-case upper bound for the queue. Actual peak usage depends on the shape of the island and the BFS frontier.
- **Output space: O(1).** Only an integer count is returned.
- **Input modification:** Yes. Land is changed to water.

### Comparing Two Extreme Cases

| Operation | 300 × 300 all land | 300 × 300 checkerboard |
|---|---:|---:|
| Outer cell inspections | 90,000 | 90,000 |
| BFS calls | 1 | 45,000 |
| Total BFS while iterations | 90,000 | 45,000 |
| Island count | 1 | 45,000 |

## Mistakes and Lessons Learned

- Check matrix bounds before accessing a neighboring cell.
- Mark cells as visited when enqueuing them, not when dequeuing them, to prevent duplicate queue entries.
- Increment the island count once per BFS call, not once per land cell.
- Nested operations do not automatically imply multiplied complexity; analyze their total work.
- Both BFS and DFS can identify connected components. Iterative BFS avoids the growing call stack of recursive DFS, which matters for large islands in Java.

