class Solution {
    public ArrayList<Integer> maxAdj(int[] arr) {
        // code here
        ArrayList<Integer> in=new ArrayList<>();
        for(int i=0;i<arr.length-1;i++){
            in.add(Math.max(arr[i],arr[i+1]));
        }
        return in;
    }
};