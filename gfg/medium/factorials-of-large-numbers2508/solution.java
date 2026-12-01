class Solution {
    public ArrayList<Integer> factorial(int n) {
        // code here
       BigInteger fact= BigInteger.ONE;
       
       for(int i=2;i<=n;i++){
           fact=fact.multiply(BigInteger.valueOf(i));
       }
       
       ArrayList<Integer> ans= new ArrayList<>();
       for(char ch : fact.toString().toCharArray()){
           ans.add(ch-'0');
       }
       return ans;
    }
}