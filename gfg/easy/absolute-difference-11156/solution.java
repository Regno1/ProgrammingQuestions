class Solution {

    int[] getDigitDiff1AndLessK(int[] arr, int k) {
        // code here
        ArrayList<Integer> in= new ArrayList<Integer>();
        int i=0;
        int j=i+1;
        for(i=0;i<arr.length;i++){
            if(arr[i]>=10 && arr[i]<k && isDiff(arr[i])){
                
                    in.add(arr[i]);
            }
        }
        int[] a= new int[in.size()];
        
        for(int m=0;m<a.length;m++){
        a[m]=in.get(m);
            
        }
        
        return a;
    }
    public boolean isDiff(int n){
        
        while(n/10>0){
            int d1=n%10;
            int d2=(n/10)%10;
            if(Math.abs(d1-d2)!=1){
                return false;
            }
            n=n/10;
        }
        
        return true;
    }
}