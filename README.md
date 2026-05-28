# Leetcode_Solution

# 14. Longest Common Prefix

## Problem
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string `""`.

## Examples
| Input | Output |
|-------|--------|
| `["flower","flow","flight"]` | `"fl"` |
| `["dog","racecar","car"]` | `""` |

## Approach
- Find the minimum length string in the array
- Compare characters one by one across all strings
- Stop as soon as a mismatch is found

## Complexity
| | Value |
|---|---|
| Time | O(S) — S = total characters across all strings |
| Space | O(1) |

## Language
Java

## Difficulty
🟡 Medium... wait — 🟢 Easy

## Status
✅ Accepted
