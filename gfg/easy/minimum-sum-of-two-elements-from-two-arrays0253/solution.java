class Solution {
    public int minSum(int[] a, int[] b) {
        // code here
        int minA=Integer.MAX_VALUE;
        int indexA=-1;
        int indexB=-1;
        int minB=Integer.MAX_VALUE;
       for(int i=0;i<a.length;i++){
           if(a[i]<minA){
               minA=a[i];
               indexA=i;
           }
       }
       for(int i=0;i<b.length;i++){
           if(b[i]<minB){
               minB=b[i];
               indexB=i;
           }
       }
       if(indexA!=indexB) {return minA+minB;}
    
        int mA2=Integer.MAX_VALUE;
        int indexA_2=-1;
        int mB2=Integer.MAX_VALUE;
        int indexB_2=-1;
        
        for(int i=0;i<a.length;i++){
            if(i!=indexA && a[i]<mA2){
                mA2=a[i];
                indexA_2=i;
            }
            if(i!=indexB && b[i]<mB2){
                mB2=b[i];
                indexB_2=i;
            }
        }
        
    return Math.min(minA+mB2 ,mA2+minB);
    }
    
}
