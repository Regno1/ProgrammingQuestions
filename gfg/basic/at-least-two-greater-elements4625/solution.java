class Solution {
    public ArrayList<Integer> findElements(int[] arr) {
        // code here
        ArrayList<Integer> in = new ArrayList<Integer>();
        Arrays.sort(arr);
        for(int i=0;i<arr.length-2;i++){
            if(arr[i]<arr[i+1] && arr[i]<arr[i+2]){
                in.add(arr[i]);
            }
        }
        return in;
    }
};