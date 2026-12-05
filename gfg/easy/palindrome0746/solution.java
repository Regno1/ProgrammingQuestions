class Solution {
    public boolean isPalindrome(int n) {
        // code here
        int pal=0;
         String s= Integer.toString(Math.abs(n));
       
        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i)!=s.charAt(s.length()-1-i)){
                return false;
            }
        }
        return true;
    }
}