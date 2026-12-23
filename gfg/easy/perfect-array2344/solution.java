class Solution {
    public boolean isPerfect(int[] arr) {
        // code here
        int n=arr.length-1;
       int i = 1;
          while (arr[i] > arr[i - 1] && i < n)
              ++i;

          // Cover middle equal part
          while (arr[i] == arr[i - 1] && i < n)
              ++i;

          // Cover last decreasing part
          while (arr[i] < arr[i - 1] && i < n)
              ++i;

          // Return true if we reached end.
          return (i == n);
    }
}
