# Third Largest

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array, **arr[]** of positive integers. Find the third largest element in it.

- Return **-1** if the third largest element is not found. 
- We need to count duplicates when considering third largest. For example, third largest in [1, 20, 20, 10, 30] is 20.

 **Examples:** 

```
Input: arr[] = [2, 4, 1, 3, 5]
Output: 3
Explanation: The third largest element in the array [2, 4, 1, 3, 5] is 3.
``` ```
Input: arr[] = [10, 2]
Output: -1
Explanation: There are less than three elements in the array, so the third largest element cannot be determined.

``` ```
Input: arr[] = [5, 5, 5]
Output: 5
Explanation: In the array [5, 5, 5], the third largest element can be considered 5, as there are no other distinct elements.
```

## Solution

**Language:** Java  
**Runtime:** 1.22 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T05:04:24.202Z  

```java
class Solution {
    public int thirdLargest(List<Integer> arr) {
        // code here
      int n = arr.size();

           // If the array has less than 3 elements, return -1
           if (n < 3) {
               return -1;
           }

           // Sort the list
           Collections.sort(arr);

           // Return the third largest element
           return arr.get(n - 3);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/third-largest-element/1)