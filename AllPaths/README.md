# AllPaths APT

## Class

```java
public class AllPaths {
    public String[] paths(TreeNode t) {
        // replace with working code
        return new String[0];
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

Write method `paths` that returns an array of all the root-to-leaf paths in the tree `t`.

- A path is written as the node values from root to leaf, joined by `"->"` (for example `"5->3->8"`).
- A leaf is a node with no children.
- The returned array must be sorted.
- The tree is not necessarily a search tree.

For example, a tree whose root-to-leaf paths are 5-2-6, 5-3-4-1, 5-3-4-7, and 5-3-8 returns `{"5->2->6", "5->3->4->1", "5->3->4->7", "5->3->8"}`.

## Parameters

| Name | Type | Description |
|---|---|---|
| `t` | `TreeNode` | The root of the binary tree (may be `null`). |

## Returns

`String[]` — every root-to-leaf path as a `"->"`-joined string, in sorted order (an empty array for an empty tree).

## Constraints

- The trees will have at most 1,024 nodes.
- The trees will have a height of at most 1,024.

## Examples

**1.**

```
t = {1, 2, x, x, 3, x, x}
returns {"1->2", "1->3"}
```

**2.** There are no nodes, so there are no root-to-leaf paths.

```
t = {x}
returns {}
```

**3.** The leaves are 3, 4, and 6.

```
t = {1, 2, 3, x, x, 4, x, x, 5, x, 6, x, x}
returns {"1->2->3", "1->2->4", "1->5->6"}
```

**4.** A large tree. The original problem page abbreviates its result as `{"1->2->..."}` rather than listing every path.

```
t = {1, 2, 3, 4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
            4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
         3, 4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
            4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
      2, 3, 4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
            4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
         3, 4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x,
            4, 5, 6, x, x, 7, x, x, 8, 9, x, x, 10, x, x}
returns {"1->2->...", ...}
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/).
