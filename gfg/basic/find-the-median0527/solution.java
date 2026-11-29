class Solution {
    public double findMedian(int[] arr) {
        // Code here.
        Arrays.sort(arr);
        if(arr.length%2==0){
            int n=arr.length/2;
            return (arr[n-1]+arr[n])/2.0;
        }else{
            return arr[arr.length/2];
        }
    }
}
