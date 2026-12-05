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