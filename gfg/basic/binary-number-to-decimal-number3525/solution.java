class Solution {
    public int binaryToDecimal(String b) {
        // code here
      int sum = 0;
              for (int i = 0; i < b.length(); i++) {
                  sum = sum * 2 + (b.charAt(i) - '0');
              }
              return sum;
    }
}