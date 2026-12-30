# LeetCode Java

[![CI](https://github.com/imbinhnt/leetcode/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/imbinhnt/leetcode/actions/workflows/ci.yml)

I practice recognizing patterns and explaining why a solution works before optimizing it.
I test edge cases in Java 21 and revisit problems each week without reading my previous code.

[Practice workflow](CONTRIBUTING.md) · [Problem note](docs/templates/problem-note.md) · [Review log](docs/review-log.md)

## Progress

| Easy | Medium | Hard | Total |
|:----:|:------:|:----:|:-----:|
| 2 | 2 | 1 | 5 |

### Pattern index

Each problem counts once, under its primary pattern. Follow a problem link to see its JUnit tests.

| Pattern | Solved | Problems |
|---|---:|---|
| Array/Hash Table | 1 | [0001 Two Sum](src/test/java/TwoSumTest.java) |
| Two Pointers | 0 | None yet |
| Sliding Window | 1 | [0003 Longest Substring Without Repeating Characters](src/test/java/LongestSubstringWithoutRepeatingCharactersTest.java) |
| Stack | 1 | [0020 Valid Parentheses](src/test/java/ValidParenthesesTest.java) |
| Binary Search | 1 | [0004 Median of Two Sorted Arrays](src/test/java/MedianOfTwoSortedArraysTest.java) |
| Linked List | 1 | [0002 Add Two Numbers](src/test/java/AddTwoNumbersTest.java) |
| Tree/BFS/DFS | 0 | None yet |
| Dynamic Programming | 0 | None yet |

## Solutions

| # | Problem | Topics | Difficulty | Time | Space | Solution | Approach | Optimization |
|---|---------|--------|:----------:|:----:|:-----:|:--------:|----------|--------------|
| 0001 | [Two Sum](https://leetcode.com/problems/two-sum/) | Array, Hash Table | Easy | O(n) | O(n) | [Java](src/main/java/TwoSum.java) | Look up the complement before storing the current index. | |
| 0020 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | String, Stack | Easy | O(n) | O(n) | [Java](src/main/java/ValidParentheses.java) | Match each closing bracket to the last unmatched opener. | |
| 0003 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters) | String, Hash | Medium | O(n) | O(1) | [Java](src/main/java/LongestSubstringWithoutRepeatingCharacters.java) | Move the window past the last duplicate inside it. | |
| 0002 | [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) | Linked List, Math | Medium | O(max(m,n)) | O(max(m,n)) | [Java](src/main/java/AddTwoNumbers.java) | Add digits from both lists and carry into the next node. | |
| 0004 | [Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | Array, Binary Search, Divide and Conquer | Hard | O(log(min(m,n))) | O(1) | [Java](src/main/java/MedianOfTwoSortedArrays.java) | Split the shorter array until both left halves precede both right halves. | Binary search on partition |

Space for 0003 assumes a fixed alphabet. Space for 0002 includes the output list.
