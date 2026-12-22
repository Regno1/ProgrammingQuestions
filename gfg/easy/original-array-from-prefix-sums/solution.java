class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> in= new ArrayList<Integer>();
        in.add(presum[0]);
        int a=presum[0];
        for(int i=1;i<presum.length;i++){
            int b=presum[i]-a;
            in.add(b);
            a=presum[i];
        }
        return in;
        
        
    }
}