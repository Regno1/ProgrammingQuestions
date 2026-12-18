class Solution {
    public int thirdLargest(List<Integer> arr) {
        // code here
      int n = arr.size();

           // If the array has less than 3 elements, return -1
           if (n < 3) {
               return -1;
           }

           // Sort the list
           Collections.sort(arr);

           // Return the third largest element
           return arr.get(n - 3);
    }
}