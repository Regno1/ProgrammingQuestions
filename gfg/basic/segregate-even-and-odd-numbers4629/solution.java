class Solution {
    void segregateEvenOdd(int arr[]) {
        // code here
    int i = 0, j = arr.length - 1;
 
         
         while(i<=j){
             if(arr[i]%2==0){
                 i++;
             }else if(arr[j]%2!=0){
                 j--;
             }else{
                 int temp=arr[i];
                 arr[i]=arr[j];
                 arr[j]=temp;
                 i++;
                 j--;
             }
             }
             int count=0;
             for(int k:arr){
                 if(k%2==0){
                     count++;
                 }else{
                     break;
                 }
             }
         
             Arrays.sort(arr,0,count);
             Arrays.sort(arr,count,arr.length);
         
     
    
    }
}