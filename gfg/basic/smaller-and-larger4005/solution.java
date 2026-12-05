class Solution {
    int[] getMoreAndLess(int[] arr, int target) {
        // code here
        int eq=0;
        int less=0;
        int more=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target) {
                eq++;
            }else if(arr[i]>target){
                more++;
            }else{
                less++;
            }
        }
        return new int[]{less+eq , more+eq};
    }
}