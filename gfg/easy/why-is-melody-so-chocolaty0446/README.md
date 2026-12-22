# Two Max Adjacent in an Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, find the maximum sum of any two adjacent elements in the array.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5]
Output: 9
Explanation: The maximum adjacent sum is 4 + 5 = 9.
``` ```
Input: arr[] = [2, 1, 3, 4]
Output: 7
Explanation: The maximum adjacent sum is 3 + 4 = 7.
```

## Solution

**Language:** Java  
**Runtime:** 1.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T17:00:24.622Z  

```java
class Solution {
    public int maxAdjSum(int[] arr) {
        // code here
        int res=Integer.MIN_VALUE;
        
       for(int i=0;i<arr.length-1;i++){
           
          res=Math.max(res,arr[i]+arr[i+1]);
            
        }
        return res;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/why-is-melody-so-chocolaty0446/1)