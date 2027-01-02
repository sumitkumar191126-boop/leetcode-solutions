class Solution {
    public int secondHighest(String s) {
     int size = s.length();
     int sec = -1;
     int large  = -1;
     for(int i = 0;i<size;i++){
        char ch = s.charAt(i);
        if(ch>='0' && ch<='9'){
        int check = ch -'0';
        if(check > large ){
          sec= large;
          large=check;
        }
        else if(check < large && check >sec){
            sec =check ;
        } }
     }  
      
     return sec ;
    }
}