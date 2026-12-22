class Solution {
    public int maxAdjSum(int[] arr) {
        // code here
        int res=Integer.MIN_VALUE;
        
       for(int i=0;i<arr.length-1;i++){
           
          res=Math.max(res,arr[i]+arr[i+1]);
            
        }
        return res;
    }
}