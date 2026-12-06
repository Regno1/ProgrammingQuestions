class Solution {
    public void rotate(int[] arr, int d) {
      int n = arr.length;
      
        d = d % n;
       rotate(arr,0,n-1);
       rotate(arr,0,d-1);
       rotate(arr,d,n-1);
    }
       public void rotate(int[] arr,int i,int j){
           
            while(i<j){
                int temp=arr[i];
                 arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
        }
        
        
    
    
}