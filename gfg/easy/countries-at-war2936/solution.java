class Solution {
    public String countryAtWar(int[] arr1, int[] arr2) {
        // code here
        int a=0;
        int b=0;
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]>arr2[i]){
                a++;
            }else if(arr1[i]<arr2[i]){
                b++;
            }
        }
        if(a>b){
            return "A";
        }else if(a<b){
            return "B";
        }
        
        return "DRAW";
    }
}