class Solution {
    boolean distinctAdjacent(int[] arr) {
        // code here
        HashMap<Integer,Integer> freq= new HashMap<Integer,Integer>();
        
        for(int num:arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        
        int maxFreq=0;
        for(int num:freq.values()){
            maxFreq=Math.max(maxFreq,num);
        }
        
     return maxFreq<=(arr.length+1)/2;
        
    }
}