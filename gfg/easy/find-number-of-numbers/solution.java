class Solution {
    public static int countDigitK(int k, int arr[]) {
        // code here
        int count=0;
        for(int i=0;i<arr.length;i++){
    int num=arr[i];
    while(num>0){
        if(num%10==k)
        count++;
        num=num/10;
    }
        }
            return count;
    }
}