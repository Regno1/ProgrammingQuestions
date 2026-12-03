class Solution {
    public int convertFive(int n) {
        // code here
        String s= Integer.toString(n);
        String a="";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                a+='5';
            }else{
                a+=s.charAt(i);
            }
            
        }
        int b= Integer.parseInt(a);
        return b;
    }
}