# Day 45 - Find Largest Value in Each Tree Row

## Problem

- **LeetCode:** 515 - Find Largest Value in Each Tree Row
- **Difficulty:** Medium
- **Pattern:** Breadth-First Search (BFS), level-order traversal

Given the root of a binary tree, return the maximum node value at each level, from top to bottom. An empty tree produces an empty list.

Constraints: 0 to 10,000 nodes; node values span the full signed 32-bit integer range.

## Example

```text
        1
       / \
      3   2
     / \   \
    5   3   9
```

Output: `[1, 3, 9]`

## Final solution

```java
public static List<Integer> largestValues(TreeNode root) {
    List<Integer> result = new ArrayList<>();

    if (root == null) {
        return result;
    }

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        int maxValue = Integer.MIN_VALUE;

        for (int i = 0; i < levelSize; i++) {
            TreeNode current = queue.remove();
            maxValue = Math.max(maxValue, current.val);

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        result.add(maxValue);
    }

    return result;
}
```

Imports: `java.util.ArrayList`, `java.util.List`, `java.util.Queue`, `java.util.ArrayDeque`.

## Approach and correctness

1. Return an empty result if the root is null.
2. Enqueue the root and process the tree level by level.
3. Capture the queue size before processing each level. Children added during the loop belong to the next level.
4. Reset the maximum to `Integer.MIN_VALUE` at the start of each level and update it for every node processed.
5. Append the maximum after all nodes at that level have been processed.

At the beginning of each outer iteration, the queue contains exactly the nodes of the current level. The inner loop processes exactly those nodes, while appending their children in left-to-right order. Consequently, the computed maximum covers every node of that level and no nodes from other levels.

Initializing the maximum to zero would fail for levels containing only negative values. `Integer.MIN_VALUE` also handles the smallest possible integer correctly.

No temporary list, sorting, or second traversal is required.

## Queue API: offer vs. add, poll vs. remove

| Method | Success | Capacity restriction or empty queue |
|---|---|---|
| `offer(e)` | Returns `true` | Returns `false` if capacity prevents insertion |
| `add(e)` | Returns `true` | Throws `IllegalStateException` if capacity prevents insertion |
| `poll()` | Returns and removes head | Returns `null` when empty |
| `remove()` | Returns and removes head | Throws `NoSuchElementException` when empty |

`ArrayDeque` grows dynamically and does not permit null elements. Both insertion methods have amortized O(1) time. In this algorithm, the level-size invariant guarantees a nonempty queue before each removal. The original solution used `poll()` correctly; the final version uses `remove()` to express that invariant and avoid a potential IDE nullability warning. This is a stylistic change, not an algorithmic optimization.

## Complexity

Let n be the number of nodes, w the maximum level width, and h the number of levels.

| Metric | Complexity |
|---|---|
| Time | O(n) |
| Auxiliary space (excluding output) | O(w) |
| Output space | O(h) |
| Total space | O(w + h) |

Each node is enqueued and removed once, with constant-time maximum updates. The queue can contain portions of two consecutive levels, but its size is bounded by O(w). The maximum accumulator uses O(1) additional space. A perfect binary tree has O(n) queue space; a skewed tree has O(1) queue space and O(n) output space.