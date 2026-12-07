class Solution {
    int majorityElement(int arr[]) {
        // code here
       int n=arr.length;
       int candidate=-1;
       int count=0;
       
     for(int i:arr){
         if(count==0){
             candidate=i;
         }
         if(i==candidate){
             count++;
         }else{
             count--;
         }
     }
     count=0;
     for(int i:arr){
         if(i==candidate){
             count++;
         }
     }
     
     
           if(count>n/2){
               return candidate;
           }
               
           
       return -1;
    }
}