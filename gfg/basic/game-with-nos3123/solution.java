class Solution {
    public ArrayList<Integer> xorArray(int[] arr) {
        // code here
        ArrayList<Integer> in = new ArrayList<>();
        for(int i=0;i<arr.length-1;i++){
            in.add(arr[i]^arr[i+1]);
        }
        in.add(arr[arr.length-1]);
        return in;
    }
}