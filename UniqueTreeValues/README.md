# UniqueTreeValues APT

## Class

```java
public class UniqueTreeValues {
    public int[] unique(TreeNode root) {
        // write code here
        return new int[0];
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

Write method `unique` that returns a sorted array of the unique values stored in the tree referenced by `root`. Each value appears once in the result, even if it is stored in several nodes.

## Parameters

| Name | Type | Description |
|---|---|---|
| `root` | `TreeNode` | The root of the binary tree. |

## Returns

`int[]` — the distinct values stored in the tree, in increasing order.

## Constraints

- The tree referenced by `root` will have at most 1,024 nodes.
- All values stored in the tree will be between 1 and 128, inclusive.

## Examples

**1.** The values 8, 7, 1, 2, 1, 2, and 2 appear in the tree; the distinct ones, sorted, are 1, 2, 7, 8.

```
root = {8, 7, 1, 2, x, x, x, x, 1, x, 2, x, 2, x, x}
returns [1, 2, 7, 8]
```

**2.** The root has two null children.

```
root = {7, x, x}
returns [7]
```

**3.**

```
root = {1, 2, 3, 4, x, x, x, x, x}
returns [1, 2, 3, 4]
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/).
