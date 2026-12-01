# Factorials of Large

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer  **n,**  find its factorial. Return a list of integers denoting the digits that make up the factorial of n.

 **Examples:** 

```
Input: n = 5
Output: [1, 2, 0]
Explanation: 5! = 1 *2* 3 *4* 5 = 120

```

```
Input: n = 10
Output: [3, 6, 2, 8, 8, 0, 0]
Explanation: 10! = 1 *2* 3 *4* 5 *6* 7 *8* 9*10 = 3628800

```

```
Input: n = 1
Output: [1]
Explanation: 1! = 1 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T17:33:26.368Z  

```java
class Solution {
    public ArrayList<Integer> factorial(int n) {
        // code here
       BigInteger fact= BigInteger.ONE;
       
       for(int i=2;i<=n;i++){
           fact=fact.multiply(BigInteger.valueOf(i));
       }
       
       ArrayList<Integer> ans= new ArrayList<>();
       for(char ch : fact.toString().toCharArray()){
           ans.add(ch-'0');
       }
       return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/factorials-of-large-numbers2508/1)