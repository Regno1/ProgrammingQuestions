class Solution {
    public String trim(String s1) {
        return s1.trim();
    }

    public int exists(String s1, String s2) {
        return s1.indexOf(s2);
        
    }

    public String titleIt(String s1) {
      
      char[] arr= s1.toCharArray();
      boolean newWord=true;
      
      for(int i=0;i<arr.length;i++){
          if(arr[i]==' '){
              newWord=true;
          }
          else if(newWord){
              arr[i]=Character.toUpperCase(arr[i]);
              newWord=false;
          }
         
         
      }
       return new String(arr);
    }

    public String casesSwap(String s1) {
      char[] arr= s1.toCharArray();
      for(int i=0;i<arr.length;i++){
          if(Character.isUpperCase(arr[i])){
              arr[i]=Character.toLowerCase(arr[i]);
          }else{
              arr[i]=Character.toUpperCase(arr[i]);
          }
          
      }
      return new String(arr);
      
      
      
      
    }
}