# Remove Occurrences in String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**  and a character  **c**. The task is to remove all the occurrences of the character in the string.

 **Examples:** 

```
Input: s = "geeksforgeeks", c = 'e'
Output: s = "gksforgks"
```

```
Input: s = "geeksforgeeks", c = 'g'
Output: s = "eeksforeeks"
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T20:17:13.630Z  

```java
class Solution {
    public void removeCharacter(StringBuilder s, char c) {
        // code here
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                s.deleteCharAt(i);
                i--;
            }
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-all-occurrences-of-a-character-in-a-string/1)