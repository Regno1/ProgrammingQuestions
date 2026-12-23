# Factorials in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** containing **n** integers, return a list containing all elements from the array that are factorial numbers of some positive integer.

- If a factorial appears multiple times, include all occurrences in the output.
- Preserve the original order.

 **Examples :** 

```
Input: arr[] = [2, 1, 5, 9]
Output: [2, 1]
Explanation: 
2 is the factorial of 2, i.e. 2! = 1 * 2 = 2
1 is the factorial of 1, i.e. 1! = 1
``` ```
Input: arr[] = [2, 5, 3, 6, 9, 12, 24]
Output: [2, 6, 24] 
Explanation:
2 is the factorial of 2, i.e. 2! = 1 x 2 = 2 
6 is the factorial of 3, i.e. 3! = 1 × 2 × 3 = 6
24 is the factorial of 4, i.e. 4! = 1 × 2 × 3 × 4 = 24
```

## Solution

**Language:** Java  
**Runtime:** 1.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T05:16:29.260Z  

```java
class Solution {
    public List<Integer> factorialNumbers(List<Integer> arr) {
        // code here
        List<Integer> in = new ArrayList<Integer>();
        
        for(int i=0;i<arr.size();i++){
            int n=arr.get(i);
            if(isFact(n)){
                 in.add(arr.get(i));
            }
                   
            }
        
        return in;
    }
    public boolean isFact(int x){
        int fact=1;
        int num=1;
        
        while(fact<x){
            fact*=num;
            num++;
        }
        return fact==x;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/factorial-number2446/1)