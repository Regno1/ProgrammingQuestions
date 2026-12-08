class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] m= new int[nums.length];
      int n=nums.length;
      int p=0;
      int ne=1;
      for(int i=0;i<n;i++){
      if(nums[i]>=0){
        m[p]=nums[i];
        p+=2;
      }else{
        m[ne]=nums[i];
        ne+=2;
      }
      }
      return m;
    }
}