# Different Adjacent Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** of integers, determine whether it is possible to rearrange the array using any number of swaps between adjacent elements - so that no two adjacent elements in the resulting array are equal.

 **Examples:** 

```
Input: arr[] = [1, 1, 2]
Output: true
Explanation: Swapping the last two elements gives [1, 2, 1], where no two adjacent elements are equal.
``` ```
Input: arr[] = [7, 7, 7, 7]
Output: false
Explanation: Every element is identical, so any arrangement will always have equal adjacent elements - no sequence of swaps can fix this.
```

## Solution

**Language:** Java  
**Runtime:** 1.02 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T18:42:10.877Z  

```java
class Solution {
    boolean distinctAdjacent(int[] arr) {
        // code here
        HashMap<Integer,Integer> freq= new HashMap<Integer,Integer>();
        
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        
        int maxFreq=0;
        for(int num:freq.values()){
            maxFreq=Math.max(maxFreq,num);
        }
        
     return maxFreq<=(arr.length+1)/2;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/distinct-adjacent-element2121/1)