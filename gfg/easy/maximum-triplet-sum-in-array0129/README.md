# Max Triplet Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr**, the task is to find the maximum triplet sum in the array.

 **Examples:** 

```
Input : arr[] = [4, 2, 7, 9]
Output : 20
Explanation: Max triplet sum is 4 + 7 + 9 = 20
``` ```
Input : arr[] = [1, 0, 8, 6, 4, 2] 
Output : 18 
Explanation: Max triplet sum is 8 + 6 + 4 = 18
``` ```
Input : arr[] = [2, 2, 1, 1] 
Output : 5
Explanation: Max triplet sum is 2 + 2 + 1 = 5
```

## Solution

**Language:** Java  
**Runtime:** 2.93 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T18:11:17.432Z  

```java
class Solution {
    public int maxTripletSum(List<Integer> arr) {
        // Code Here
        Collections.sort(arr);
        int sum=0;
        int j=arr.size()-1;
       
        for(int i=0;i<3;i++){
            sum+=arr.get(j);
            j--;
        }
        return sum;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-triplet-sum-in-array0129/1)