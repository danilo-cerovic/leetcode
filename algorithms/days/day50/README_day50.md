# Day 50 – Max Area of Island (BFS)

## Problem

**LeetCode 695 | Medium | Matrix, Graph, BFS**

Given a binary integer matrix, return the maximum number of cells in any island. Land cells (`1`) are connected horizontally or vertically, not diagonally. Return `0` if there is no land. Matrix dimensions are between 1 and 50.

## Approach

Scan the entire matrix. Whenever an unvisited land cell is found, run BFS to calculate the area of its connected component. Update the maximum area after each traversal.

Mark each land cell as water (`0`) before adding it to the queue. This prevents duplicate visits and eliminates the need for a separate visited matrix.

## Java implementation

```java
import java.util.ArrayDeque;
import java.util.Queue;

public class MaxAreaOfIsland {
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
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
}
```

## Complexity analysis

- **Time:** O(m × n). The outer scan visits every cell, and all BFS traversals together process each land cell once, checking four neighbors. Each `Math.max()` call takes constant time.
- **Auxiliary space:** O(m × n) worst-case upper bound for the queue. Actual peak queue size depends on island shape. The directions array and counters use constant space.
- **Input modification:** Yes. Land cells are changed to water in place.

## Lessons learned

- Number of Islands counts connected components; Max Area of Island measures each component and retains the maximum.
- A traversal helper can return a computed result rather than `void`.
- Marking only the starting cell is insufficient: every discovered neighbor must be marked before enqueueing. Otherwise duplicate visits, incorrect areas, and potentially unbounded traversal can occur.
- Keep all visitation logic inside the BFS helper.
- Both BFS and DFS are suitable for this problem; BFS avoids recursive call-stack growth.

