# Day 44 – Minimum Depth of Binary Tree

## Problem

- LeetCode 111 – Minimum Depth of Binary Tree
- Difficulty: Easy
- Pattern: Breadth-First Search (BFS), level tracking, early termination

Find the number of nodes on the shortest path from the root to a leaf. A leaf has no children. An empty tree has depth zero.

## Solution

```java
public static int minDepth(TreeNode root) {
    if (root == null) {
        return 0;
    }

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    int depth = 1;

    while (!queue.isEmpty()) {
        int levelSize = queue.size();

        for (int i = 0; i < levelSize; i++) {
            TreeNode current = queue.remove();

            if (current.left == null && current.right == null) {
                return depth;
            }

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        depth++;
    }

    return depth;
}
```

Imports: `java.util.Queue` and `java.util.ArrayDeque`.

The original solution was retained, with `size` renamed to `levelSize` for readability. The final return is unreachable for a valid, finite, non-empty binary tree.

## Approach

1. Return zero for an empty tree.
2. Add the root to a FIFO queue and initialize depth to one.
3. Capture the queue size before processing each level.
4. Return the current depth immediately when the first leaf is encountered.
5. Enqueue non-null children and increment depth after processing the entire level.

## Why BFS instead of DFS?

BFS processes nodes in nondecreasing order of depth. Therefore, the first leaf encountered is guaranteed to have minimum depth. DFS may explore a deep subtree before discovering a much shallower leaf in another subtree. A standard DFS solution compares the minimum depths of both subtrees; it cannot generally stop at the first leaf.

For example, if the root has a large left subtree and its right child is a leaf, left-first BFS processes only three nodes: the root, its left child, and its right child. It returns depth two. Right-first BFS would process only two nodes in this example.

## Complexity

| Metric | Complexity |
|---|---|
| Worst-case time | O(n) |
| Best-case time | O(1) |
| Auxiliary space | O(w) |
| Output space | O(1) |

Here, n is the number of nodes and w is the maximum tree width. The queue can contain parts of two consecutive levels, but its size remains O(w). For a skewed tree, auxiliary space is O(1). For a wide tree, it can be O(n). Early termination can substantially reduce the actual number of processed nodes.

## Key takeaways

- BFS is particularly useful for finding the nearest node satisfying a condition.
- A missing child does not make a node a leaf unless both children are absent.
- Capture the level size before enqueuing children.
- Early termination improves practical performance without changing worst-case complexity.
