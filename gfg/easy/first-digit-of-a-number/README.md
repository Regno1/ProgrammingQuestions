# First Digit of Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n,** find the first digit of the number.

 **Examples:** 

```
Input: n = 123
Output: 1

```

```
Input: n = 976
Output: 9
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T17:31:20.643Z  

```java
class Solution {
    public int firstDigit(int n) {
        // code here
       
        while(n>9){
            n=n/10;
            
        }
        return n;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/first-digit-of-a-number/1)