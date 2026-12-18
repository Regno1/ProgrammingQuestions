class Solution {
    public int getCount(int[] arr, int x, int y) {
        // code here
       int i=0;
       int n=arr.length;
       for( i=0;i<n;i++){
           if(arr[i]==x){
               break;
           }
       }
       if(i>=n-1){
           return -1;
       }
       int j=0;
       for(j=n-1;j>=0;j--){
           if(arr[j]==y){
               break;
           }
       }
       if(j<=0){
           return -1;
       }
        return j-i-1;
    }
}