class Solution {
    public List<Integer> factorialNumbers(List<Integer> arr) {
        // code here
        List<Integer> in = new ArrayList<Integer>();
        
        for(int i=0;i<arr.size();i++){
            int n=arr.get(i);
            if(isFact(n)){
                 in.add(arr.get(i));
            }
                   
            }
        
        return in;
    }
    public boolean isFact(int x){
        int fact=1;
        int num=1;
        
        while(fact<x){
            fact*=num;
            num++;
        }
        return fact==x;
    }
}