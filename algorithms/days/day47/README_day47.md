# Day 47 – Flood Fill (DFS)

## LeetCode 733 – Flood Fill

**Difficulty:** Easy  
**Topic:** Matrix traversal, recursive Depth-First Search (DFS)

## Problem

Given an `m × n` image, a starting pixel `(sr, sc)` and a new `color`, recolor the starting pixel and every pixel connected to it through horizontally or vertically adjacent pixels of the same original color. Diagonal connections are not allowed. Return the modified image.

Constraints: `1 <= m, n <= 50`, pixel values and colors range from 0 to 65535, and the starting coordinates are valid.

## Final Java Solution

```java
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
```

## Approach and Correctness

1. Save the original color before modifying the image.
2. Return immediately if the original and new colors are equal.
3. Reject coordinates outside the matrix or pixels whose color differs from the original color. Java's short-circuit evaluation ensures that bounds are checked before accessing the pixel.
4. Recolor each valid pixel before visiting its neighbors. Since the colors differ, the new color also marks the pixel as visited.
5. Recursively explore all four neighbors using independent coordinate offsets.

Every recolored pixel is reachable from the starting pixel through original-color pixels. Every such reachable pixel is eventually explored because each valid pixel examines all four neighbors. Recoloring before recursion prevents repeated processing and cycles. No separate visited matrix is needed.

## Key Lessons

- Keep the current coordinates unchanged while calculating neighboring positions. Using `row += direction[0]` and `col += direction[1]` incorrectly accumulates offsets across iterations.
- A helper method is useful because recursion needs the additional `originalColor` parameter.
- The helper returns `void` because all recursive calls modify the same matrix in place.
- Store fixed direction offsets in a `private static final` field to avoid repeated array allocations. `final` protects the reference, not the array contents.
- Combine boundary and color checks into one base case.

## Complexity

Let `k` be the number of pixels in the connected region.

| Metric | Complexity |
|---|---|
| Time | O(k), worst case O(m × n) |
| Auxiliary space | O(k), worst case O(m × n) recursion stack |
| Direction offsets | O(1) |
| Additional visited matrix | Not required |
| Additional output allocation | O(1), input modified in place |

If the colors are equal, time and auxiliary space are O(1). Each recolored pixel makes four recursive calls, including calls that immediately return. Deep recursion can cause `StackOverflowError` depending on JVM stack configuration.

## BFS vs. DFS

| Aspect | Day 46 – BFS | Day 47 – DFS |
|---|---|---|
| Traversal | Breadth-first | Depth-first |
| Data structure | Queue | Call stack |
| Mark visited | Before enqueueing | Before recursive exploration |
| Worst-case time | O(m × n) | O(m × n) |
| Worst-case auxiliary space | O(m × n) | O(m × n) |
| Recursive stack overflow risk | No | Yes |

Both approaches produce the same recolored image. BFS is preferable when shortest paths in an unweighted graph are required; either approach works for Flood Fill.
