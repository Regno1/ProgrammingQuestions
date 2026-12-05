class Solution {
    public String toggleCase(String s) {
        // code here
        String a="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isUpperCase(ch)){
                a+=Character.toLowerCase(ch);
                
            }else{
                a+=Character.toUpperCase(ch);
            }
        }
        return a;
    }
}
