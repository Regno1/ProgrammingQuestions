class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        // code here
        ArrayList<Integer> in= new ArrayList<>();
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                in.add(i);
                if(i!=n/i){
                in.add(n/i);
            }
            }
            
            
        }
        Collections.sort(in);
        return in;
    }
}