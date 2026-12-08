class Solution {
    public boolean isProductEven(ArrayList<Integer> arr) {
        // code here.
        int sum=1;
        for(int i:arr){
            sum*=i;
        }
        
        return sum%2==0;
    }
}