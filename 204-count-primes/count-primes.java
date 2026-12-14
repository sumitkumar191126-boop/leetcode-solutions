class Solution {
    public int countPrimes(int n) {
       /// JO METHOD MAINE SOCHA HAI WOH METHOD KO BOLTE HAIN  
       ///         " SIEVE OF ERATOSTHENES " 
      
       int count = 0;
       boolean[] prime = new boolean[n];
       
       for(int i =2;i<n;i++){
        prime[i]=true;
       }
       
       for(int i=2 ;i*i<n;i++){
        if(prime[i]){
            for(int j = i*i ;j<n;j+=i){
                prime[j]=false;
            }
        }
       }
       for(int i=2;i<n;i++){
        if(prime[i]){
            count++;
        }
       }
            return count ;
    }
}