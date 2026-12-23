class Solution {
    public ArrayList<Integer> mergeNsort(int[] arr1, int[] arr2) {
        // code here
        ArrayList<Integer> in =new  ArrayList<Integer>();
        for(int i:arr1){
            in.add(i);
        }
        for(int i:arr2){
            if(!in.contains(i)){
            in.add(i);    
            }
            
          
           
    }
      Collections.sort(in);
     return in;
    }
  
}
