# TreeTighten APT

## Class

```java
public class TreeTighten {
    public TreeNode tighten(TreeNode t) {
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

Write method `tighten` that removes every node that has exactly one child (either left or right), replacing each such node with its single child. The process is applied repeatedly, so that when it finishes every node has either zero or two children.

For example, in the tree from example 1 below, the nodes with one child are 22, 18, and 15. Each is removed and replaced by its single child. Removing 22 makes 8 the left child of 13. Removing both 18 and 15 makes 25 the right child of 13.

The method modifies the tree and returns the root of the tightened tree.

## Parameters

| Name | Type | Description |
|---|---|---|
| `t` | `TreeNode` | The root of the tree to tighten. |

## Returns

`TreeNode` — the root of the tightened tree, in which every node has either zero or two children. This may be a different node than `t` if the root itself had a single child.

## Constraints

- The trees will have between 1 and 1,024 nodes.
- The trees will have a height of at most 1,024.

## Examples

**1.** The single-child nodes 22, 18, and 15 are removed.

```
t = {13, 22, 8, 5, x, x, 7, x, x, x, 18, 15, x, 25, x, x, x}
returns {13, 8, 5, x, x, 7, x, x, 25, x, x}
```

**2.** The root has no children, so nothing changes.

```
t = {5, x, x}
returns {5, x, x}
```

**3.** The root contains 1 and has a single left child, so the root is replaced by that child.

```
t = {1, 2, x, x, x}
returns {2, x, x}
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/).
