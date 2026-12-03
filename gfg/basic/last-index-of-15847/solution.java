class Solution {
    public int lastIndex(String s) {
        // code here
        int m=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                m=i;
            }
        }
        return m;
    }
}