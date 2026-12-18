class Solution {
    public int maxTripletSum(List<Integer> arr) {
        // Code Here
        Collections.sort(arr);
        int sum=0;
        int j=arr.size()-1;
       
        for(int i=0;i<3;i++){
            sum+=arr.get(j);
            j--;
        }
        return sum;
    }
}
