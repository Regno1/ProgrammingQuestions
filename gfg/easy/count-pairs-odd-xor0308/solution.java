class Solution {
    public int countXorPair(int[] arr) {
        // code here
        int oddCnt=0;
        int evenCnt=0;
        
      for (int num : arr) {
                if ((num & 1) == 1) {
                    oddCnt++;
                }
                else {
                    evenCnt++;
                }
            }
        
        int res=oddCnt*evenCnt;
        return res;
    }
}