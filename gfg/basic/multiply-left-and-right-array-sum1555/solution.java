class Solution {
    public int multiply(int[] arr) {
        // code here
        int suml=0;
        int sumr=0;
        int i=0;
        int j=arr.length-1;
        while(i<=j){
            if(i<j){
                 suml+=arr[i];
            }
           
            sumr+=arr[j];
            i++;
            j--;
        }
        return suml*sumr;
    }
}
