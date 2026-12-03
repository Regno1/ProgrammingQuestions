class Solution {
    public ArrayList<Integer> getAlternates(int arr[]) {
        // Code Here
        ArrayList<Integer> in= new ArrayList<>();
        for(int i=0;i<arr.length;i+=2){
            in.add(arr[i]);
        }
        return in;
    }
}