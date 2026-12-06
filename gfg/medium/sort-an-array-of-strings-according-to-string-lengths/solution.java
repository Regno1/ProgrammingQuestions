class Solution {
    public void sortByLength(String[] arr) {
        // code here
       
        Arrays.sort(arr, Comparator.comparingInt(String::length));
    }
}
