# Day 52 – Rotting Oranges

## Problem

[LeetCode 994 – Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium

**Topics:** Matrix, Graph, Multi-source BFS

Given an `m x n` grid, each cell contains `0` (empty), `1` (fresh orange), or `2` (rotten orange). Every minute, fresh oranges adjacent horizontally or vertically to rotten oranges become rotten simultaneously. Return the minimum number of minutes required to rot all fresh oranges, or `-1` if this is impossible. If there are no fresh oranges initially, return `0`.

Constraints: `1 <= m, n <= 10`; cell values are 0, 1, or 2.

## Approach – Multi-source BFS

1. Scan the matrix, enqueue every initially rotten orange, and count fresh oranges.
2. Process the queue one level at a time. Each level represents one minute.
3. For each valid fresh neighbor, mark it rotten immediately, decrement `freshCount`, and enqueue it.
4. Stop when the queue is empty or no fresh oranges remain.
5. Return elapsed minutes if all fresh oranges have rotted; otherwise return `-1`.

## Java implementation

```java
package days.day52;

import java.util.ArrayDeque;
import java.util.Queue;

public class RottingOranges {
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public static int orangesRotting(int[][] grid) {
        int minutes = 0;
        int freshCount = 0;
        Queue<int[]> queue = new ArrayDeque<>();
        int rows = grid.length;
        int cols = grid[0].length;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == 2) {
                    queue.offer(new int[]{row, col});
                } else if (grid[row][col] == 1) {
                    freshCount++;
                }
            }
        }

        while (!queue.isEmpty() && freshCount > 0) {
            minutes++;
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                int[] current = queue.remove();
                int currentRow = current[0];
                int currentCol = current[1];

                for (int[] direction : DIRECTIONS) {
                    int nextRow = currentRow + direction[0];
                    int nextCol = currentCol + direction[1];

                    if (nextRow < 0 || nextRow >= rows
                            || nextCol < 0 || nextCol >= cols
                            || grid[nextRow][nextCol] != 1) {
                        continue;
                    }

                    grid[nextRow][nextCol] = 2;
                    freshCount--;
                    queue.offer(new int[]{nextRow, nextCol});
                }
            }
        }

        return freshCount == 0 ? minutes : -1;
    }
}
```

This version applies the three readability refactorings discussed: combined loop condition, cached dimensions, and `levelSize` naming. It preserves the original algorithm.

## Example: simultaneous propagation

| Minute | Grid | Fresh count |
|---|---|---:|
| 0 | `2 1 1 1 2` | 3 |
| 1 | `2 2 1 2 2` | 1 |
| 2 | `2 2 2 2 2` | 0 |

Result: `2`. All initial sources are enqueued before BFS starts. Capturing the queue size prevents newly rotten oranges from spreading until the next minute.

## Complexity analysis

- **Time: O(m × n).** Initial scan visits every cell. Each orange is enqueued and dequeued at most once, and each processed orange checks four neighbors. The nested BFS loops do not multiply into a higher complexity because their total work is bounded by the number of cells. For a square grid, this is O(n²).
- **Auxiliary space: O(m × n).** The queue may initially contain almost every cell (or every cell if all oranges are rotten). The directions array and counters use constant space.
- **Input mutation:** The grid is modified in place, so no separate visited matrix is required.

## Key lessons

- Multi-source BFS starts from all sources simultaneously rather than running independent BFS traversals.
- Initial state is minute zero; one BFS level corresponds to one elapsed minute.
- Mark cells when enqueuing, not when dequeuing, to avoid duplicate processing.
- `freshCount` detects unreachable oranges and prevents an extra minute after the last fresh orange rots.
- Diagonal adjacency does not count.
- If a level cannot spread and fresh oranges remain, the queue eventually empties and the result is `-1`.
