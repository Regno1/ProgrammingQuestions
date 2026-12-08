class Solution {
    public int lastWordLen(String s) {
        // code here
        s=s.trim();
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                count=0;
            }else{
                count++;
            }
                
            
        }

        return count;
        
    }
}