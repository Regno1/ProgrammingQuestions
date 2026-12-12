class Solution {
    public int findMissing(int[] arr1, int[] arr2) {
        // code here
        int miss=0;
        
        for(int i=0;i<arr1.length;i++){
           miss^=arr1[i];
            }
            
        for(int j=0;j<arr2.length;j++){
            miss^=arr2[j];
        }
        return miss;
    }
}