# String Functions

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings  **s1**  and  **s2**, perform the following operations on s1:

- trim() should remove all leading and trailing spaces from s1.
- exists() should find the first occurrence of s2 in s1 and return its index. If s2 is not present, return -1.
- titleIt() should convert the first character of each word in s1 to uppercase.
- casesSwap() should swap the case of every character in s1.

Implement these operations and return the required results.

 **Examples:** 

```
Input: s1 = "hello", s2 = "llo"
Output:
hello 
2 
Hello 
HELLO
```

```
Input: s1 = " Hello World ", s2 = "geek"
Output:
Hello World
-1
Hello World
hELLO wORLD
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-01T14:39:48.285Z  

```java
class Solution {
    public String trim(String s1) {
        return s1.trim();
    }

    public int exists(String s1, String s2) {
        return s1.indexOf(s2);
        
    }

    public String titleIt(String s1) {
      
      char[] arr= s1.toCharArray();
      boolean newWord=true;
      
      for(int i=0;i<arr.length;i++){
          if(arr[i]==' '){
              newWord=true;
          }
          else if(newWord){
              arr[i]=Character.toUpperCase(arr[i]);
              newWord=false;
          }
         
         
      }
       return new String(arr);
    }

    public String casesSwap(String s1) {
      char[] arr= s1.toCharArray();
      for(int i=0;i<arr.length;i++){
          if(Character.isUpperCase(arr[i])){
              arr[i]=Character.toLowerCase(arr[i]);
          }else{
              arr[i]=Character.toUpperCase(arr[i]);
          }
          
      }
      return new String(arr);
      
      
      
      
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/string-functions-i/1)