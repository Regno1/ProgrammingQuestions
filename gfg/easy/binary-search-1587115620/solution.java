class Solution {
    public int firstSearch(int[] arr, int k) {
        // Code Here
        int count=-1;
       for(int i=0;i<arr.length;i++){
           if(arr[i]==k){
               count=i;
               break;
           }
       }
        return count;
    }
}