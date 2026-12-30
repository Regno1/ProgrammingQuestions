# Duplicates in Limited Range Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of size **n**, containing elements from the range **1** to **n**, and each element appears at most **twice**, return an array of all the integers that appears twice.

 **Note:** You can return the elements in any order.

 **Examples:** 

```
Input: arr[] = [2, 3, 1, 2, 3]
Output: [2, 3] 
Explanation: 2 and 3 occur more than once in the given array.
``` ```
Input: arr[] = [3, 1, 2] 
Output: []
Explanation: There is no repeating element in the array, so the output is empty.
```

## Solution

**Language:** Java  
**Runtime:** 0.17 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T18:02:53.804Z  

```java
class Solution {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
       ArrayList<Integer> ans = new ArrayList<>();

               for (int i = 0; i < arr.length; i++) {
                   int idx = Math.abs(arr[i]) - 1;

                   if (arr[idx] < 0) {
                       ans.add(Math.abs(arr[i]));
                   } else {

                       // mark as visited
                       arr[idx] = -arr[idx]; 
                   }
               }

               return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-duplicates-in-an-array/1)