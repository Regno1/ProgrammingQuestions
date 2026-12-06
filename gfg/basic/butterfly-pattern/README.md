# Butterfly Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a number  **n**, print Butterfly pattern using  **'*'** character **.** The pattern contains  **2n - 1 rows**, with the upper half expanding from 1 to n stars on each side and the lower half contracting from n - 1 to 1 star on each side, with spaces separating the two halves.

 **Examples:** 

```
Input: n = 4
Output:
 **  
   
 * * 
  *** 
 * * 
   
 **  
Explanation: The pattern contains 7 rows, expanding from 1 to 4 stars on each side and then contracting symmetrically.
```

```
Input: n = 5 
Output: 
 **  
   
 * * 
      
    * 
      
 * * 
   
 ** 
Explanation: The pattern contains 9 rows, expanding from 1 to 5 stars on each side and then contracting symmetrically.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T16:59:06.975Z  

```java
class Solution {
    public void printButterflyPattern(int n) {
        // code here
        int spaces = 2 * n - 1;
               int stars = 0;
               for (int i = 1; i <= 2 * n - 1; i++) {

                   if (i <= n) {
                       stars++;
                       spaces -= 2;
                   }
                   else {
                       stars--;
                       spaces += 2;
                   }

                   for (int j = 1; j <= stars; j++) {
                       System.out.print("*");
                   }

                   for (int j = 1; j <= spaces; j++) {
                       System.out.print(" ");
                   }
                   for (int j = 1; j <= stars; j++) {
                       if (j != n) {
                           System.out.print("*");
                       }
                   }

                   System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/butterfly-pattern/1)