class Solution {
    public boolean armstrongNumber(int n) {
        // code here
        String s=Integer.toString(n);
        int org=n;
        int b=s.length();
        int sum=0;
        while(n>0){
            int a=n%10;
            sum+= Math.pow(a,b);
            n=n/10;
        }
        if(sum==org){
            return true;
        }
        return false;
    }
}