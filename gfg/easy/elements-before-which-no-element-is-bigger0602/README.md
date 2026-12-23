# Count Prefix Maximums

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr** of integers, find the number of elements such that all the elements before them are smaller. The first element is always counted since there are no elements before it.

 **Examples** :

```
Input: arr = [10, 40, 23, 35, 50, 7]
Output: 3
Explanation: The elements 10, 40, and 50 are such that all preceding elements are smaller. Thus, the count is 3.
``` ```
Input: arr = [5, 4, 1]
Output: 1
Explanation: Only the first element 5 is such that all preceding elements (none in this case) are smaller. Thus, the count is 1.
```

## Solution

**Language:** Java  
**Runtime:** 0.5 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T05:06:11.091Z  

```java
class Solution {
    public int countElements(int[] arr) {
        // code here
        int count=1;
        int maxElem=arr[0];
        for(int i=0;i<arr.length;i++){
           if(arr[i]>maxElem){
                count++;
                maxElem=arr[i];
            }
            
        }
        return count;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/elements-before-which-no-element-is-bigger0602/1)