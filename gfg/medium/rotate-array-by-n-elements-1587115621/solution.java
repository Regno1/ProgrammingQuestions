class Solution {
    public void rotateArr(int arr[], int d) {
        // code here
    int n = arr.length;
            if (n <= 1) return; 
            d = d % n; 
            if (d == 0) return; 

            reverse(arr, 0, d - 1);

            
            reverse(arr, d, n - 1);

            
            reverse(arr, 0, n - 1);
        }
    private void reverse(int arr[],int i,int j){
        while(i<j){
            
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
}