class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s) ; 
    int n = s.length();
   int ascii = 1 ;
        for(int i = 0 ;i<n ;i++){
             int sum = 0;
            if(i%2 == 0){
              char ch =   s.charAt(i) ;
            ascii = (int)ch ;
            }
           if(i%2 == 1){
             int no = s.charAt(i)-'0'; 
             sum = sum + ascii + no ;
            sb.setCharAt(i,(char)sum) ;
             }
            
        }
        return sb.toString() ;
    }
}