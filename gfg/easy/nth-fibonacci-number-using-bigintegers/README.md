# Nth Fibonacci using Java BigInteger

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given one integer  **n**. Your task is to find nth Fibonacci Number. You have to return value of nth fibonacci number in BigInteger.

 **Examples:** 

```
Input: n = 50
Output: 12586269025
Explanation: 50th Fibonacci number is 12586269025.

```

```
Input: n = 6
Output: 8
Explanation: 6th Fibonacci number is 8.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T17:40:58.378Z  

```java
import java.math.BigInteger;

class Solution {
    public static BigInteger fib(int n) {
        // code here
        if (n == 0)
                   return BigInteger.ZERO;
               if (n == 1)
                   return BigInteger.ONE;

               BigInteger a = BigInteger.ZERO;
               BigInteger b = BigInteger.ONE;
        for(int i=2;i<=n;i++){
            BigInteger c= a.add(b);
            a=b;
            b=c;
        }
        return b;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-fibonacci-number-using-bigintegers/1)