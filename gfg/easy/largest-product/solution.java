class Solution {
    public int findMaxProduct(int[] arr, int k) {
        // code here
        
        int prevProduct=1;
        
        for(int i=0;i<k;i++){
            prevProduct*=arr[i];
        }
        
        int maxProduct=prevProduct;
        
        for(int i=1;i<=arr.length-k;i++){
            int curr_product = (prevProduct / arr[i - 1]) * arr[i + k - 1];

                        maxProduct = Math.max(maxProduct, curr_product);

                       prevProduct = curr_product;
        }
        return maxProduct;
    }
}