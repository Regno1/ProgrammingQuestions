# Min Decrement by K Operations to Limit Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array  **arr[]** and an integer **k**. In one operation you can choose any element of array and decrease its value by k.

Find the **minimum** number of operation such that all the elements in the array becomes less or equal to **k**.

 **Examples:** 

```
Input: arr[] = [5, 3, 2, 6, 8] and k = 5
Output: 2
Explanation: 
Elements 5, 3, and 2 are already less than or equal to 5.
Element 6 can be reduced by 5 in one operation to become 1.
Element 8 can be reduced by 5 in one operation to become 3.
Thus, a total of 2 operations are required.

``` ```
Input: arr[] = [2, 6, 4, 8, 1, 6] and k = 4 
Output: 3 
Explanation: 
Elements 2, 4, and 1 are already less than or equal to 4.
Each occurrence of 6 can be reduced by 4 in one operation to become 2, requiring 2 operations.
Element 8 can be reduced by 4 in one operation to become 4, requiring 1 operation.
Therefore, the minimum number of operations required is 3.
```

## Solution

**Language:** Java  
**Runtime:** 1.29 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T17:26:02.467Z  

```java
class Solution {
    public int minOps(int[] arr, int k) {
        // code here
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>k){
                int n=arr[i];
                while(n>k){
                    n=n-k;
                    count++;
                }
            }
        }
        return count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/reducing-walls4443/1)