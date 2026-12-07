class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        
        int[] a= new int[]{-1,-1};
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]==arr[i-1]){
                a[0]=i;
                a[1]=arr[i];
                break;
            }
        }
        return a;
    }
}
