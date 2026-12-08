class Solution {
    int lastIndex(String s, char c) {
        // code here
        int count=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                count=i;
            }
        }
        return count;
    }
}
