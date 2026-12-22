import java.util.*;

class Solution {
    public ArrayList<Integer> findEvenOccurrences(int[] arr) {
        // code here
        HashMap<Integer,Integer> freq= new HashMap<>();
    
        
       for(int num:arr){
           freq.put(num,freq.getOrDefault(num,0)+1);
       }
       ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> added= new HashSet<>();
        
       
       for(int num:arr){
           if(freq.get(num)%2==0 && !added.contains(num)){
               added.add(num);
               ans.add(num);
           }
       }
       
       if(ans.isEmpty()){
           ans.add(-1);
       }
       return ans;
    }
}
      
