class Solution {
    public int product(int arr[]) {
        // code here
        int prod=1;
       for(int i=0;i<arr.length;i++){
          
          prod= (int)((prod * (long)arr[i])% 1000000007);
       }
        
        
        return prod;
    }
}