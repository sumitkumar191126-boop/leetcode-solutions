class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean [][] can = new boolean[128][128];

        for (char[] m : mappings){
        can [m[0]][m[1]] = true ; }

        int n = s.length() ; int m = sub.length() ;

        for (int i = 0 ; i+m<=n;i++){
            boolean ok = true ;
            for(int j = 0 ;j<m ; j++){
                char x= sub.charAt(j);
                char y = s.charAt(i+j);
                if(x != y && !can[x][y]){
                    ok = false  ; 
                    break ;
                }
            }
            if(ok) return true ; 
        } 
        return false ; 
    }
}