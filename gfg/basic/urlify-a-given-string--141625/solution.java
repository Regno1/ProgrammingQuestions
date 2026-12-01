class Solution {
    static String URLify(String s) {
        // code here
        String a="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                a+="%20";
            }else{
                a+=s.charAt(i);
            }
        }
        return a;
    }
}