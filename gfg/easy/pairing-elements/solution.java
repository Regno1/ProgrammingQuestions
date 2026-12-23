class Solution {
    public ArrayList<ArrayList<Integer>> arrayOfPairs(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> in= new ArrayList<>();
        
        int i=0;
        int j=arr.length-1;
        while(i<=j){
            ArrayList<Integer> a= new ArrayList<>();
            a.add(arr[i]);
            a.add(arr[j]);
            in.add(a);
            i++;
            j--;
        }
        return in;
    }
}