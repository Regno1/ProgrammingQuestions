class Solution {

    String substring(String s, int l, int r) {
        String a="";
        // code here
        
        for(int i=l;i<=r;i++){
            a+=s.charAt(i);
        }
        return a;
        
        
    }
}
