# FindPath APT

## Class

```java
public class FindPath {
    public String path(TreeNode root, int target) {
        // write code here
        return "0";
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

Write method `path` that returns the path from the root of a tree to a target node, written as a string of zeros and ones: `"0"` for a step to the left child and `"1"` for a step to the right child.

- If the target value appears in more than one node, return the **shortest** path.
- If more than one path is the shortest, return the one that comes **first alphabetically**.
- If no node contains the target, return `"nopath"`.
- If the target is at the root, the path is the empty string `""`.

## Parameters

| Name | Type | Description |
|---|---|---|
| `root` | `TreeNode` | The root of the binary tree. |
| `target` | `int` | The value to search for. |

## Returns

`String` — the shortest path of `0`s and `1`s from the root to a node holding `target` (ties broken alphabetically), `""` if the root holds it, or `"nopath"` if no node does.

## Constraints

- The tree referenced by `root` will have at most 1,024 nodes.

## Examples

**1.** Both children hold the target, and the left one comes first alphabetically.

```
root   = {5, 2, x, x, 2, x, x}
target = 2
returns "0"
```

**2.** The target is at the root, so the path is empty.

```
root   = {8, 1, x, x, 2, x, x}
target = 8
returns ""
```

**3.** There are two paths to 3: left-left (`"00"`) and right (`"1"`). The shortest is `"1"`.

```
root   = {1, 2, 3, x, x, 4, x, x, 3, x, x}
target = 3
returns "1"
```

**4.** There are two paths to 3: left-left (`"00"`) and right-left (`"10"`). They are the same length, and `"00"` comes first alphabetically.

```
root   = {1, 2, 3, x, x, 4, x, x, 2, 3, x, x, x}
target = 3
returns "00"
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/).
