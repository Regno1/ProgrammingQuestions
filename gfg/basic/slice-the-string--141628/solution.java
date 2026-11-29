class Solution {
    public String sliceString(String s) {
        // code here
        
        String a="";
        for(int i=1;i<s.length()-1;i++){
            a+=s.charAt(i);
        }
        
        return a;
    }
}