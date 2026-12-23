class Solution {
    public int minTime(int[] a, int[] b) {
        // code here
        int t1=a[0];
        int t2=b[0];
        for(int i=1;i<a.length;i++){
            if(i%2!=0){
                t1+=b[i];
                t2+=a[i];
            }else{
                 t1+=a[i];
            t2+=b[i]; 
            }
          
        }
        
        return (t1<t2)? t1:t2; 
    }
}