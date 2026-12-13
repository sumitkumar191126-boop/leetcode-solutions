class Solution {
    public String longestCommonPrefix(String[] strs) {
      int n = strs.length ;
        String a = strs[0] ;
        for(int i = 0 ;i<a.length(); i++){
            char ch = a.charAt(i) ;
            for(int j = 1 ;j<n ;j++){
                if(i>= strs[j].length()  || strs[j].charAt(i) != ch  ){
                   return a.substring(0,i);
                }
            }
        }
        return a ;
    }
}