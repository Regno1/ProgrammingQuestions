# Check for Bitonic with Same Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of non-negative integers, determine whether the array is perfect. An array is considered perfect if it first strictly increases, then remains constant, and finally strictly decreases. Any of these three parts can be empty.

### Examples:
```
Input: arr[] = [1, 8, 8, 8, 3, 2]
Output: true
Explanation: The array [1, 8, 8, 8, 3, 2] first increases in the range [0, 1], stays constant in the range [1, 3], and then decreases in the range [3, 4]. Thus, the array is perfect.
``` ```
Input: arr[] = [1, 1, 2, 2, 1]
Output: false
Explanation: The array does not follow the required pattern of strictly increasing, constant, and then strictly decreasing.
```

## Solution

**Language:** Java  
**Runtime:** 1.32 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T18:26:42.638Z  

```java
class Solution {
    public boolean isPerfect(int[] arr) {
        // code here
        int n=arr.length-1;
       int i = 1;
          while (arr[i] > arr[i - 1] && i < n)
              ++i;

          // Cover middle equal part
          while (arr[i] == arr[i - 1] && i < n)
              ++i;

          // Cover last decreasing part
          while (arr[i] < arr[i - 1] && i < n)
              ++i;

          // Return true if we reached end.
          return (i == n);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/perfect-array2344/1)