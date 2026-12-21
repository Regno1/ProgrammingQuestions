# Absolute Digit Diff 1 in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** and a number **k,** find all the numbers less than **k** that have at least two digits and the absolute difference between every adjacent digit of that number should be **1**.

 **Note:** Return an empty list if no such number is present.

 **Examples:** 

```
Input: arr[] = [7, 98, 56, 43, 45, 23, 12, 8], k = 54
Output: [43, 45, 23, 12]
Explanation: 43 45 23 12 all these numbers have adjacent digits diff as 1 and they are less than 54.
``` ```
Input: arr[] = [87, 89, 45, 235, 465, 765, 123, 987, 499, 655], k = 1000
Output: [87, 89, 45, 765, 123, 987]
Explanation: 87 89 45 765 123 987 all these numbers have adjacent digits diff as 1 and they are less than 1000.

```

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T19:16:26.163Z  

```java
class Solution {

    int[] getDigitDiff1AndLessK(int[] arr, int k) {
        // code here
        ArrayList<Integer> in= new ArrayList<Integer>();
        int i=0;
        int j=i+1;
        for(i=0;i<arr.length;i++){
            if(arr[i]>=10 && arr[i]<k && isDiff(arr[i])){
                
                    in.add(arr[i]);
            }
        }
        int[] a= new int[in.size()];
        
        for(int m=0;m<a.length;m++){
        a[m]=in.get(m);
            
        }
        
        return a;
    }
    public boolean isDiff(int n){
        
        while(n/10>0){
            int d1=n%10;
            int d2=(n/10)%10;
            if(Math.abs(d1-d2)!=1){
                return false;
            }
            n=n/10;
        }
        
        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/absolute-difference-11156/1)