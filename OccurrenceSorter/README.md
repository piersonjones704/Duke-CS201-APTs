# OccurrenceSorter APT

## Class

```java
public class OccurrenceSorter {
    public String[] sorter(String[] words, String[] collection) {
        // you write code here
        return words;
    }
}
```

## Problem Statement

Write method `sorter` that returns a `String[]` containing the same strings as `words`, sorted by how many times each one occurs in `collection`, with the least frequently occurring string first. If two strings occur the same number of times, they are sorted alphabetically.

Each String in `collection` is a space-separated sequence of strings. For example, the single String `"one two three"` represents the strings `"one"`, `"two"`, and `"three"`.

## Parameters

| Name | Type | Description |
|---|---|---|
| `words` | `String[]` | The strings to sort. |
| `collection` | `String[]` | Space-separated sequences of strings in which occurrences are counted. |

## Returns

`String[]` — the strings from `words`, ordered from fewest to most occurrences in `collection`, with ties in alphabetical order.

## Constraints

- Each string in `collection` has exactly one space between each sequence of lowercase characters.
- Both `words` and `collection` contain between 1 and 50 Strings, inclusive.

## Examples

**1.** "three" occurs once, "one" occurs twice, and "two" occurs three times.

```
words      = ["one", "two", "three"]
collection = ["one two one two", "vorpal blade", "three musketeers",
              "two dogs", "snickersnack"]
returns ["three", "one", "two"]
```

**2.** "this" and "is" each occur four times, and "a" and "test" each occur six times. Ties are broken alphabetically.

```
words      = ["this", "is", "a", "test"]
collection = ["is this a test or is this not a test",
              "this is clearly a test", "no and nope not a test",
              "it might be a test", "this is not a test at all"]
returns ["is", "this", "a", "test"]
```

**3.** None of the strings in `words` occur in `collection`, so they are returned in alphabetical order.

```
words      = ["green", "ideas", "sleep", "furiously"]
collection = ["four score and seven", "years ago",
              "something happened and we have this speech"]
returns ["furiously", "green", "ideas", "sleep"]
```

---

This work is copyright © Owen Astrachan and is licensed under a [Creative Commons Attribution-Share Alike 3.0 Unported License](http://creativecommons.org/licenses/by-sa/3.0/).
