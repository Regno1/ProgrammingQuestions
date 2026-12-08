class Solution {
    public static ArrayList<Integer> valEqualToPos(int[] arr) {
        // code here
        ArrayList<Integer> in=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(i+1==arr[i]){
                in.add(arr[i]);
            }
        }
        return in;
    }
}
