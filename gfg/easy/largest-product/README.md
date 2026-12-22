# Max Product K Sized Subarray

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**  and an integer **k**. You have to find the maximum product of k contiguous elements in the array.   **Examples:** 

```
Input: arr[] = [1, 2, 3, 4] and k = 2
Output: 12 
Explanation: The sub-array of size 2 will be 3 4 and the product is 12.

``` ```
Input: arr[] = [1, 6, 7, 8] and k = 3
Output: 336
Explanation: The sub-array of size 3 will be 6 7 8 and the product is 336.
```

## Solution

**Language:** Java  
**Runtime:** 1.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T16:10:04.585Z  

```java
class Solution {
    public int findMaxProduct(int[] arr, int k) {
        // code here
        
        int prevProduct=1;
        
        for(int i=0;i<k;i++){
            prevProduct*=arr[i];
        }
        
        int maxProduct=prevProduct;
        
        for(int i=1;i<=arr.length-k;i++){
            int curr_product = (prevProduct / arr[i - 1]) * arr[i + k - 1];

                        maxProduct = Math.max(maxProduct, curr_product);

                       prevProduct = curr_product;
        }
        return maxProduct;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-product/1)