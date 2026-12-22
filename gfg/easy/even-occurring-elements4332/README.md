# Even Occurring Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array arr[] of integers, find and return the elements with even occurrences in the array. If no such element exists, return -1. Elements should be returned in order of occurrence.

 **Examples** :

```
Input: arr[] = [9, 12, 23, 10, 12, 12, 15, 23, 14, 12, 15]
Output: [12, 15, 23]
Explanation: The numbers 12, 15, and 23 each appear an even number of times.
``` ```
Input: arr[] = [23, 12, 56, 34, 32]
Output: [-1]
Explanation: Every number in the array occurs an odd number of times.
```

## Solution

**Language:** Java  
**Runtime:** 0.92 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T16:47:42.171Z  

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> findEvenOccurrences(int[] arr) {
        // code here
        HashMap<Integer,Integer> freq= new HashMap<>();
    
        
       for(int num:arr){
           freq.put(num,freq.getOrDefault(num,0)+1);
       }
       ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> added= new HashSet<>();
        
       
       for(int num:arr){
           if(freq.get(num)%2==0 && !added.contains(num)){
               added.add(num);
               ans.add(num);
           }
       }
       
       if(ans.isEmpty()){
           ans.add(-1);
       }
       return ans;
    }
}
      

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/even-occurring-elements4332/1)