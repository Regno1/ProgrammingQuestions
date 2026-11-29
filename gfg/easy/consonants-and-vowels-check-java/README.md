# Check Consonants and Vowels

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string  **s,**  containing only lowercase letters. Count the number of vowels and the number of consonants.

- If vowel count > consonant return 1.
- If vowel count < consonant return -1.
- If vowel count = consonant return 0.

 **Examples:** 

```
Input: s = thequickbrownfoxjumpsoverthelazydog
Output: -1
Explanation: The string contains 11 vowels and 24 consonants. Since the number of consonants is greater than the number of vowels, the output is -1
```

```
Input: s = aaaaaa
Output: 1
Explanation: The string contains 6 vowels and 0 consonants. Since the number of consonants is lesser than the number of vowels, the output is 1
```

```
Input: s = abab
Output: 0
Explanation: The string contains 2 vowels and 2 consonants. Since the number of consonants is same as than the number of vowels, the output is 0
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T18:10:24.718Z  

```java
class Solution {
    static int checkString(String s) {
        // code here
       int v=0;
        int c=0;
        s=s.trim();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a' ||
            s.charAt(i)=='e' 
            || s.charAt(i)=='i' 
            || s.charAt(i)=='o' 
            || s.charAt(i)=='u' ){
                v++;
            }else {
                c++;
            }
        }
        if(v>c){
            return 1;
        }else if(v<c){
            return -1;
        }
        return 0;
        
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/consonants-and-vowels-check-java/1)