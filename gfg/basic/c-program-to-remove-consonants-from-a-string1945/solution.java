class Solution {
    String remConsonants(String s) {
        // code here
        String a="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u' ){
                a+=s.charAt(i);
            }
            else if(s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u' ){
                a+=s.charAt(i);
            }
        }
        return a;
    }
};