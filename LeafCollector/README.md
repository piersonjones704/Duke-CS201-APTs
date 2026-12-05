# LeafCollector APT

## Class

```java
public class LeafCollector {
    public String[] getLeaves(TreeNode tree) {
        // replace with working code
        return null;
    }
}
```

The `TreeNode` class is provided when the method is tested:

```java
public class TreeNode {
    int info;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { info = x; }
    TreeNode(int x, TreeNode lNode, TreeNode rNode) { info = x; left = lNode; right = rNode; }
}
```

**Tree notation in the examples:** a tree is written as its pre-order traversal, with each null child written as `x`. For example, the tree with root 8, left subtree rooted at 4 (whose right child is 6), and right subtree rooted at 12 (whose children are 10 and 15) is written `8, 4, x, 6, x, x, 12, 10, x, x, 15, x, x`.

## Problem Statement

Write method `getLeaves` that finds and removes the leaves of a binary tree, repeating this in a sequence of rounds until the tree is empty. The method returns an array with one string for each round of leaf removal.

- Within a round, leaves are visited with an in-order traversal (left, then right).
- Each round is represented by a string of the removed leaf values separated by spaces.
- The returned array has as many strings as there are rounds before the tree is empty.

For the tree `8, 4, x, 6, x, x, 12, 10, x, x, 15, x, x`, the first round removes the leaves 6, 10, and 15, giving `"6 10 15"`. The next round removes 4 and 12, giving `"4 12"`. That leaves just the root, `"8"`. So the method returns `{"6 10 15", "4 12", "8"}`.

Hint: `String.join(" ", list)`, where `list` is an `ArrayList`, is useful for building the string for a round.

## Parameters

| Name | Type | Description |
|---|---|---|
| `tree` | `TreeNode` | The root of the binary tree (never `null`). |

## Returns

`String[]` — one string per round of leaf removal, each listing the leaf values removed in that round from left to right.

## Constraints

- The tree will not be empty (`root` is not `null`).
- The trees will have a height of at most 1,024 nodes.

## Examples

**1.** The example described above.

```
tree = {8, 4, x, 6, x, x, 12, 10, x, x, 15, x, x}
returns ["6 10 15", "4 12", "8"]
```

**2.** The tree has one leaf at first (the left child), then only the root.

```
tree = {1, 2, x, x, x}
returns ["2", "1"]
```

**3.** The first round is `"68 85 75 69"`, reading left to right.

```
tree = {3, 73, 68, x, x, 85, x, x, 8, 77, 75, x, x, 69, x, x, x}
returns ["68 85 75 69", "73 77", "8", "3"]
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/). The original problem notes that it is based on one found at [LeetCode](https://leetcode.com/).
