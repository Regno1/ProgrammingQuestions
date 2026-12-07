class Solution {
    int findSum(int[] arr) {
        // code here
        int sum=0;
        Set<Integer> in= new HashSet<Integer>();
        for(int i=0;i<arr.length;i++){
            in.add(arr[i]);
        }
        for(int i:in){
            sum+=i;
        }
        return sum;
    }
}