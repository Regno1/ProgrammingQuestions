# Original Array from Prefix Sums

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **presum[]** representing the prefix sums of an original array, reconstruct and return the original array.

The prefix sum at index i represents the sum of all elements from index 0 to i in the original array.

 **Examples:** 

```
Input: presum[] = [5, 7, 10, 11, 18]
Output: [5, 2, 3, 1, 7]
Explanation: The given presum array [5, 7, 10, 11, 18] is sum of prefixes of [5, 2, 3, 1, 7] 
Prefix sum array for the output array can be validated as {5, 5+2, 5+2+3, 5+2+3+1, 5+2+3+1+7} = {5, 7, 10, 11, 18}
``` ```
Input: presum[] = [45, 57, 63, 78, 89, 97]
Output: [45, 12, 6, 15, 11, 8]
Explanation: The given presum array [45, 57, 63, 78, 89, 97] is sum of prefixes of [45, 12, 6, 15, 11, 8]. 
Prefix sum array for the output array can be validated as {45, 45+12, 45+12+6, 45+12+6+15, 45+12+6+15+11, 45+12+6+15+11+8} = [45, 57, 63, 78, 89, 97]
```

## Solution

**Language:** Java  
**Runtime:** 1.38 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T18:01:19.489Z  

```java
class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> in= new ArrayList<Integer>();
        in.add(presum[0]);
        int a=presum[0];
        for(int i=1;i<presum.length;i++){
            int b=presum[i]-a;
            in.add(b);
            a=presum[i];
        }
        return in;
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/original-array-from-prefix-sums/1)