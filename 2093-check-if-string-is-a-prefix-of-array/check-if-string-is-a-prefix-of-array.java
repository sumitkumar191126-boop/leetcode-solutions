class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int m  = words.length ;
        String str = "";
         for(int j=0;j<m;j++){
                str =(str + words[j]);
                if(str.length() > n){return false ;}

                  for(int i = 0;i<str.length() ;i++){
                       if(str.charAt(i)==s.charAt(i)){
                      continue;
                      }
                      else return false ;
                      } 
                      
                         if(str.length() == n)return true;
            }
       return false ;
    }
}