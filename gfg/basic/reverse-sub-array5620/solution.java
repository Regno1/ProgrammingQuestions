class Solution {
    public static ArrayList<Integer> reverseSubArray(ArrayList<Integer> arr, int l,
                                                     int r) {
       ArrayList<Integer> in= new ArrayList<Integer>(arr);
       
       int idx=r-1;
       
       for(int i=l-1;i<=r-1;i++){
           in.set(i,arr.get(idx--));
       }
       return in;
    }
}