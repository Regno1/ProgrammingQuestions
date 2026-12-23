class Solution {
    public int countElements(int[] arr) {
        // code here
        int count=1;
        int maxElem=arr[0];
        for(int i=0;i<arr.length;i++){
           if(arr[i]>maxElem){
                count++;
                maxElem=arr[i];
            }
            
        }
        return count;
    }
}
