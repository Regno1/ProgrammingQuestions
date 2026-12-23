class Solution {
    public int specialIntegers(int[] arr) {
        // code here
        HashSet<Integer> in=new HashSet<Integer>();
        
        for(int i:arr){
            in.add(i);
        }
        int count=0;
        for(int i:in){
            if(in.contains(i+1) && in.contains(i-1)){
                count++;
            }
        }
        
        return count;
    }
}