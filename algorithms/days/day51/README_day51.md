# Day 51 – Max Area of Island (Recursive DFS)

## Problem

- **LeetCode:** [695. Max Area of Island](https://leetcode.com/problems/max-area-of-island/)
- **Difficulty:** Medium
- **Topics:** Matrix, Graph, Depth-First Search, Recursion

Given an `m x n` binary matrix, return the maximum area of an island. An island consists of horizontally or vertically connected cells containing `1`. Diagonal connections do not count. Return `0` if no island exists.

## Approach

1. Iterate through every cell in the matrix.
2. When a land cell is found, start a recursive DFS.
3. Return `0` if the current position is outside the matrix or contains water.
4. Mark the current land cell as visited by setting it to `0` before exploring its neighbors.
5. Return `1` plus the areas returned by the four recursive calls.
6. Update the maximum island area.

## Java Implementation

```java
public static int maxAreaOfIsland(int[][] grid) {
    int maxArea = 0;
    int rows = grid.length;
    int cols = grid[0].length;

    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (grid[i][j] == 1) {
                int area = dfs(grid, i, j);
                maxArea = Math.max(area, maxArea);
            }
        }
    }
    return maxArea;
}

private static int dfs(int[][] grid, int row, int column) {
    if (row < 0 || row >= grid.length
            || column < 0 || column >= grid[0].length
            || grid[row][column] == 0) {
        return 0;
    }

    grid[row][column] = 0;

    return 1 + dfs(grid, row + 1, column)
            + dfs(grid, row - 1, column)
            + dfs(grid, row, column + 1)
            + dfs(grid, row, column - 1);
}
```

## Complexity Analysis

- **Time complexity:** O(m × n). The outer loops inspect every cell. Each land cell is processed at most once and generates exactly four additional DFS calls. For an island of `k` cells, there are `4k + 1` DFS calls, including the initial call and calls that terminate immediately. The four recursive branches therefore do not imply exponential complexity.
- **Auxiliary space complexity:** O(m × n) in the worst case, due to the recursive call stack. More precisely, O(d), where `d` is the maximum recursion depth.
- **Input mutation:** The matrix is modified in place; no separate visited matrix is required.

## Key Lessons

- The base case must reject both out-of-bounds positions and water or previously visited cells.
- Mark cells as visited before exploring their neighbors to prevent cycles.
- Every valid land cell contributes `1` to the island area. Without this contribution, every recursive call eventually returns `0`.
- Recursive return values can aggregate results without a shared counter.
- Recursive DFS may cause `StackOverflowError` on large connected islands.

## BFS vs. DFS

| Feature | BFS (Day 50) | Recursive DFS (Day 51) |
|---|---|---|
| Time | O(m × n) | O(m × n) |
| Auxiliary space upper bound | O(m × n) | O(m × n) |
| Traversal storage | Queue | Call stack |
| Area calculation | Increment counter | Sum recursive results |
| Separate visited matrix | Not required | Not required |
| Recursion stack overflow risk | No | Yes |

Both approaches are valid. Recursive DFS is concise, while iterative BFS avoids recursion-depth limitations.
