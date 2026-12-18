class Solution {
    public int maxScore(int[] cardpoints, int k) {
      int n = cardpoints.length;
     
       
        int temp = Integer.MAX_VALUE ;
        int check = n-k;
         for(int i = 0;i<=k;i++){
             int  sum = 0;
            for(int j = i ; j<i+check;j++){
                sum=sum+cardpoints[j];
            }
           if(temp > sum ){temp = sum ;}
         }
         int max = 0;
        if(n==k){
             for(int i = 0;i<n;i++){
            max=max+cardpoints[i];
         }
         return max ;
        }
         for(int i = 0;i<n;i++){
            max=max+cardpoints[i];
         }
         int result = max - temp ;
         return result ;
    }
}