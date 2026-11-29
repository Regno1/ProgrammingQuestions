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