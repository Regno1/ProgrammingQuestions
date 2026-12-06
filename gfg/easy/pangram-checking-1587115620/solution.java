class Solution {
    public static boolean checkPangram(String s) {
        // code here
        for(char ch='a';ch<='z';ch++){
            boolean a= false;
            for(int j=0;j<s.length();j++){
                if(Character.toLowerCase(s.charAt(j))==ch){
                    a=true;
                    break;
                }
            }
            if(!a){
                return false;
            }
        }
        return true;
    }
}