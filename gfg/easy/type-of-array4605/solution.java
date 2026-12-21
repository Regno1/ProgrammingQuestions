class Solution {
    int typeOfArr(int arr[]) {
        int n=arr.length;
        int i=0;
        int max=0;
        int index=-1;
        int type=0;
        for(i=0;i<n;i++){
        if(arr[i]>max){
            max=arr[i];
            index=i;
        }
        }
        
        if(max==arr[n-1] && arr[0]<arr[1]){
            type=1;
            
        }
        else if(max==arr[0] && arr[n-1]<arr[n-2]){
            type=2;
        }else if(arr[(n+index-1)%n] > arr[(n+index+1)%n]){
         type=4;
        }
        else{
            type=3;
        }
        
        return type;
        
    }
}
