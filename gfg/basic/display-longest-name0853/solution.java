class Solution {
    public String longest(String[] arr) {
        // code here
        int max=0;
        String a="";
        for(int i=0;i<arr.length;i++){
            if(arr[i].length()>max){
                max=arr[i].length();
                a=arr[i];
            }
            
        }
        return a;
    }
}