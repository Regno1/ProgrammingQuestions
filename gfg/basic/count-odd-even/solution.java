class Solution {
    public int[] countOddEven(int[] arr) {
        // Code here
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                count++;
            }
        }
        
        return new int[]{count,arr.length-count};
    }
}