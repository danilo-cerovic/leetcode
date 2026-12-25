# Day 49 – Number of Islands (Recursive DFS)

**LeetCode:** 200 | **Difficulty:** Medium | **Topics:** Matrix, Graph, DFS, Connected Components

## Problem

Given an `m × n` grid containing `'1'` (land) and `'0'` (water), count the islands. Land cells belong to the same island when connected horizontally or vertically. Diagonal connections do not count.

Constraints: `1 <= m, n <= 300`.

## Approach

Scan the entire grid. Whenever an unvisited land cell is found, start a recursive DFS to mark its entire connected component as water, then increment the island count. The original grid doubles as the visited structure.

## Final Java implementation

```java
public static int numIslands(char[][] grid) {
    int rows = grid.length;
    int cols = grid[0].length;
    int islandCount = 0;

    for (int row = 0; row < rows; row++) {
        for (int col = 0; col < cols; col++) {
            if (grid[row][col] == '1') {
                dfs(grid, row, col);
                islandCount++;
            }
        }
    }

    return islandCount;
}

private static void dfs(char[][] grid, int row, int col) {
    if (row < 0 || row >= grid.length
            || col < 0 || col >= grid[0].length
            || grid[row][col] == '0') {
        return;
    }

    grid[row][col] = '0';

    dfs(grid, row - 1, col);
    dfs(grid, row + 1, col);
    dfs(grid, row, col - 1);
    dfs(grid, row, col + 1);
}
```

## Complexity analysis

- **Time:** O(m × n). The outer loops scan every cell. Across all DFS traversals, each land cell is processed once and generates four neighbor calls. Calls that encounter water or invalid coordinates return immediately.
- **Auxiliary space:** O(m × n) in the worst case, due to the recursive call stack. More precisely, O(d), where d is the maximum recursion depth.
- **Visited matrix:** Not required.
- **Input mutation:** Yes. Land cells are changed to water.

## BFS vs. recursive DFS

| Property | BFS | Recursive DFS |
|---|---|---|
| Traversal state | Queue | Call stack |
| Mark visited | Before enqueueing | On entry, before exploring neighbors |
| Time | O(m × n) | O(m × n) |
| Worst-case auxiliary space upper bound | O(m × n) | O(m × n) |
| Additional visited matrix | No | No |
| Recursion stack overflow risk | No | Yes |

BFS delays processing until a cell is dequeued, so marking only at dequeue time can allow duplicate queue entries. Recursive DFS enters the next call immediately, so marking on entry is sufficient in this sequential implementation. Repeated calls to already visited cells return at the base case.

For a fully connected 300 × 300 grid, recursive DFS can require up to 90,000 land-cell stack frames (plus a terminating call), potentially causing `StackOverflowError`. Iterative BFS or iterative DFS is preferable when large components must be handled reliably.

## Lessons learned

- Mark the current cell before exploring its neighbors to prevent cyclic recursion.
- Centralize boundary and visited checks in the recursive base case for readability.
- A direction array and loop are also valid; checking neighbors before calling DFS avoids unnecessary calls. Four explicit recursive calls are a concise alternative for fixed four-direction connectivity.
- Nested traversal does not imply quadratic time in the number of cells: connected components are disjoint and each land cell is processed once.
- In-place marking eliminates the visited matrix, not the memory used by the call stack.
