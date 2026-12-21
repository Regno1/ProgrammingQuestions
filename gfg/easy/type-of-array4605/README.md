# Type of array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array **arr[]** having unique elements. Your task is to return the type of array described below.

- Return 1 if the array is in ascending order. 
- Return 2 if the array is in descending order
- Return 3 if the array is in descending rotated order
- Return 4 if the array is in ascending rotated order

You may assume that the input array is always one of the four types.

 **Examples:** 

```
Input: arr[] = [2, 1, 5, 4, 3]
Output: 3
Explanation: Descending rotated, rotate 2 times left.
``` ```
Input: arr[] = [3, 4, 5, 1, 2]
Output: 4
Explanation: Ascending rotated, rotate 2 times right. 
```

## Solution

**Language:** Java  
**Runtime:** 0.46 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T19:00:48.031Z  

```java
class Solution {
    int typeOfArr(int arr[]) {
        int n=arr.length;
        int i=0;
        int max=0;
        int index=-1;
        int type=0;
        for(i=0;i<n;i++){
        if(arr[i]>max){
            max=arr[i];
            index=i;
        }
        }
        
        if(max==arr[n-1] && arr[0]<arr[1]){
            type=1;
            
        }
        else if(max==arr[0] && arr[n-1]<arr[n-2]){
            type=2;
        }else if(arr[(n+index-1)%n] > arr[(n+index+1)%n]){
         type=4;
        }
        else{
            type=3;
        }
        
        return type;
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/type-of-array4605/1)