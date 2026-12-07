class Solution {
    public int minValueToBalance(List<Integer> arr) {
        // code here
        int sum1=0;
        int sum2=0;
        int i=0;
        int j=arr.size()-1;
        while(i<arr.size()/2){
            sum1+=arr.get(i);
            sum2+=arr.get(j);
            i++;
            j--;
        }
         return Math.abs(sum1-sum2);
    }
};