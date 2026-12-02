class Solution {
    public void reverseArray(int arr[]) {
        // code here
       int[] temp= new int[arr.length];
       int j=0;
       for(int i=arr.length-1;i>=0;i--){
           temp[j]=arr[i];
           j++;
       }
       for(int i=0;i<arr.length;i++){
           arr[i]=temp[i];
       }
    }
}