# Min Sum Conditional Pair From Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two arrays **a[]** and **b[]** of the same size, find the minimum sum of two elements such that one element is from a[] and the other is from b[], and they are not at the same index in their respective arrays.

 **Examples** :

```
Input: a[] = [5, 4, 13, 2, 1], b[] = [2, 3, 4, 6, 5]
Output: 3
Explanation: The minimum sum is obtained by taking 1 from a[] and 2 from b[]. The sum is 1 + 2 = 3.
``` ```
Input: a[] = [5, 4, 13, 1], b[] = [3, 2, 6, 1]
Output: 3
Explanation: The minimum sum is obtained by taking 1 from a[] and 2 from b[]. We can't take 1 from b[] as it is at the same index.
```

## Solution

**Language:** Java  
**Runtime:** 1.28 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T15:28:08.738Z  

```java
class Solution {
    public int minSum(int[] a, int[] b) {
        // code here
        int minA=Integer.MAX_VALUE;
        int indexA=-1;
        int indexB=-1;
        int minB=Integer.MAX_VALUE;
       for(int i=0;i<a.length;i++){
           if(a[i]<minA){
               minA=a[i];
               indexA=i;
           }
       }
       for(int i=0;i<b.length;i++){
           if(b[i]<minB){
               minB=b[i];
               indexB=i;
           }
       }
       if(indexA!=indexB) {return minA+minB;}
    
        int mA2=Integer.MAX_VALUE;
        int indexA_2=-1;
        int mB2=Integer.MAX_VALUE;
        int indexB_2=-1;
        
        for(int i=0;i<a.length;i++){
            if(i!=indexA && a[i]<mA2){
                mA2=a[i];
                indexA_2=i;
            }
            if(i!=indexB && b[i]<mB2){
                mB2=b[i];
                indexB_2=i;
            }
        }
        
    return Math.min(minA+mB2 ,mA2+minB);
    }
    
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-sum-of-two-elements-from-two-arrays0253/1)