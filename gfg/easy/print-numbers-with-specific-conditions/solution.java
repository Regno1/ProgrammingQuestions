class Solution {
    public ArrayList<Integer> printNumbers(int n) {
        // code here
        ArrayList<Integer> in= new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(i==7) break;
            if(i%3!=0){
            in.add(i);
            }
            
        }
        return in;
    }
}