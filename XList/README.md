# XList APT

## Class

```java
public class XList {
    String[] transform(ListNode list) {
        // you write code here
        return new String[]{"xx"};
    }
}
```

The `ListNode` class is provided when the method is tested:

```java
public class ListNode {
    int info;
    ListNode next;
    ListNode(int x) { info = x; }
    ListNode(int x, ListNode node) { info = x; next = node; }
}
```

In the examples below, a linked list is written as a list of values, so `[1,4,9,12]` represents the list `1 -> 4 -> 9 -> 12`.

## Problem Statement

Write method `transform` that returns a `String[]` with one String for each node in the linked list `list`. Each String contains as many `'x'` characters as the value in the `info` field of the corresponding node.

More formally, the String at index `k` of the returned array has length `N` if the k-th node of `list` has an `info` value of `N`.

## Parameters

| Name | Type | Description |
|---|---|---|
| `list` | `ListNode` | The first node of the linked list. |

## Returns

`String[]` — one String per node, in list order, where each String is made of `'x'` characters and its length equals that node's value.

## Constraints

- `list` contains at most 100 nodes.
- The values in each node of `list` are between 1 and 50, inclusive.

## Examples

**1.**

```
list = [1, 2, 3]
returns ["x", "xx", "xxx"]
```

**2.**

```
list = [10, 3]
returns ["xxxxxxxxxx", "xxx"]
```

**3.**

```
list = [1, 1, 1, 1, 1]
returns ["x", "x", "x", "x", "x"]
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/).
