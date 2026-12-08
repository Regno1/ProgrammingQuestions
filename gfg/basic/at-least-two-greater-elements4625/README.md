# At Least Two Greater

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array arr[] of distinct elements, return all elements that have at least two greater elements in the array. Return these elements in ascending order.

 **Examples:** 

```
Input: arr[] = [2, 8, 7, 1, 5]
Output: [1, 2, 5] 
Explanation: Here we return an array contains 1, 2, 5 as all of these have at least two greater elements in the given array.
```

```
Input: arr[] = [7, -2, 3, 4, 9, -1]
Output: [-2, -1, 3, 4]
Explanation:  Here we return an array contains -2,  -1,  3,  4 as all of these have at least two greater elements.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T20:05:30.713Z  

```java
class Solution {
    public ArrayList<Integer> findElements(int[] arr) {
        // code here
        ArrayList<Integer> in = new ArrayList<Integer>();
        Arrays.sort(arr);
        for(int i=0;i<arr.length-2;i++){
            if(arr[i]<arr[i+1] && arr[i]<arr[i+2]){
                in.add(arr[i]);
            }
        }
        return in;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/at-least-two-greater-elements4625/1)