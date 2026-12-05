class Solution {
    public static boolean isPalinArray(int[] arr) {
        // code here.
        for(int i=0;i<arr.length;i++){
            String s=Integer.toString(arr[i]);
            
            for(int j=0;j<=s.length()/2;j++){
                if(s.charAt(j)!=s.charAt(s.length()-j-1))
                return false;
            }
        }
        return true;
    }
}