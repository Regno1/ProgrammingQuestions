class Solution {
    public String removeSpaces(String s) {
        // code here
        String a="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=' '){
                a+=s.charAt(i);
            }
        }
        return a;
    }
}