# Day 46 – Flood Fill (BFS)

## Problem

[LeetCode 733 – Flood Fill](https://leetcode.com/problems/flood-fill/) — Easy

Given an image represented by an integer matrix, a starting pixel `(sr, sc)`, and a new color, recolor the entire four-directionally connected region containing the starting pixel and having its original color. Diagonal connections are not allowed. Zero is a valid color, not a special obstacle.

## Example

```text
Input:          Output:
1 1 1           2 2 2
1 1 0           2 2 0
1 0 1           2 0 1

sr = 1, sc = 1, color = 2
```

## Final Java solution

```java
public static int[][] floodFillBfs(
        int[][] image, int sr, int sc, int color) {
    int originalColor = image[sr][sc];
    if (originalColor == color) {
        return image;
    }

    int rows = image.length;
    int cols = image[0].length;
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    Queue<int[]> queue = new ArrayDeque<>();
    image[sr][sc] = color;
    queue.offer(new int[]{sr, sc});

    while (!queue.isEmpty()) {
        int[] current = queue.remove();
        int row = current[0];
        int col = current[1];
        for (int[] direction : directions) {
            int nextRow = row + direction[0];
            int nextCol = col + direction[1];
            if (nextRow >= 0 && nextRow < rows
                    && nextCol >= 0 && nextCol < cols
                    && image[nextRow][nextCol] == originalColor) {
                image[nextRow][nextCol] = color;
                queue.offer(new int[]{nextRow, nextCol});
            }
        }
    }
    return image;
}
```

## Approach and correctness

1. Save the original color and return immediately if it equals the new color.
2. Recolor the starting pixel and enqueue its coordinates.
3. Remove a pixel and examine its four neighbors using the direction offsets.
4. For every in-bounds neighbor with the original color, recolor it before enqueuing it.
5. Repeat until the queue is empty.

Every discovered pixel is reachable through the original-color region. Every reachable pixel is eventually discovered because all four neighbors of each queued pixel are examined. Since the new color differs from the original color, recoloring prevents duplicate enqueues. No separate visited matrix is needed. The input matrix is modified in place.

## Key lesson: mark as visited when enqueuing

Consider four connected pixels:

```text
A B
C D
```

If pixels are recolored only when dequeued, A enqueues C and B, C enqueues D, and B enqueues D again before D is processed. The queue contains duplicate entries. On larger grids, repeated processing can grow combinatorially.

Recoloring D immediately when C discovers it prevents B from enqueuing it again. The starting pixel must also be recolored before entering the loop. The equal-color guard is essential because otherwise recoloring does not mark a pixel as visited.

## Matrix traversal pattern

- `image.length`: number of rows.
- `image[0].length`: number of columns.
- `Queue<int[]>`: stores row and column coordinates.
- Direction offsets remove four nearly identical conditional blocks.
- Bounds must be checked before accessing a neighbor.
- Level-by-level processing is unnecessary for this problem.

## Complexity

Let `m` and `n` be the matrix dimensions and `k` the number of pixels in the connected region.

| Metric | Complexity |
|---|---|
| Time | O(k), worst case O(m × n) |
| Auxiliary space | O(k) upper bound, worst-case bound O(m × n) |
| Equal-color case | O(1) time and space |
| Direction offsets | O(1) |
| Additional output storage | O(1), returns the input matrix |

Each discovered pixel is enqueued and dequeued once, and at most four neighbors are examined per pixel.
