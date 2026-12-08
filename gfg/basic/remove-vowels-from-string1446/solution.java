class Solution {
    public String removeVowels(String s) {
        // code here
        String a="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u'){
                a+=s.charAt(i);
            }        }
    return a;
        
    }
}