class Solution {
    public static ArrayList<Integer> alternateSort(int[] arr) {
        // code here
        Arrays.sort(arr);
        ArrayList<Integer> in= new ArrayList<>();
        int i=0;
        int j=arr.length-1;
        while(i<=j){
            if(i==j){
                in.add(arr[j]);
                break;
            }
            in.add(arr[j]);
            in.add(arr[i]);
            i++;
            j--;
        }
        return  in;
    }
}
