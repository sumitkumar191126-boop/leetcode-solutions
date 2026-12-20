class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
             int n = word.length();
        int m = chars.length();
        int sum = 0;
        for(int i =0;i<m;i++){
            int k=0;
              int lim = limits[i];
            for(int  j = 0;j<n;j++){
                if(chars.charAt(i)==word.charAt(j)){
                    k++;
                if( k <= lim) {
                    sum = sum + 1;
                 }
            } }
        }
        return sum ;
    }
}