# Break and Continue

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer  **n**, generate and return a list of numbers from 1 to n according to the following rules:

- Skip any number divisible by 3.
- Stop the iteration when a number divisible by 7 is encountered.
- Include all other numbers in the result.

 **Examples:** 

```
Input: n = 15
Output: [1, 2, 4, 5]
Explanation:
3 is skipped because it is divisible by 3 (continue).
6 is skipped for the same reason.
When 7 is encountered, the loop terminates (break).
```

```
Input: n = 20
Output: [1, 2, 4, 5]
Explanation:
3 is skipped because it is divisible by 3 (continue).
6 is skipped for the same reason.
When 7 is encountered, the loop terminates (break).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-27T17:56:08.013Z  

```java
class Solution {
    public ArrayList<Integer> printNumbers(int n) {
        // code here
        ArrayList<Integer> in= new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(i==7) break;
            if(i%3!=0){
            in.add(i);
            }
            
        }
        return in;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-numbers-with-specific-conditions/1)