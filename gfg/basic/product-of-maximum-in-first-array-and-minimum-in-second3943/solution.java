
class Solution {

    public long minMaxProduct(int[] arr1, int[] arr2) {
        // code here
     Arrays.sort(arr1);
     Arrays.sort(arr2);
     int max=arr1[arr1.length-1];
     int min=arr2[0];
     
     return (long)max*min;
      
    }
}