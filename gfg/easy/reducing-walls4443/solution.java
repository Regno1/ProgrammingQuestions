class Solution {
    public int minOps(int[] arr, int k) {
        // code here
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>k){
                int n=arr[i];
                while(n>k){
                    n=n-k;
                    count++;
                }
            }
        }
        return count;
    }
}