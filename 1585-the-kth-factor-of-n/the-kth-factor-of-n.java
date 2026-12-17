class Solution {
    public int kthFactor(int n, int k) {
        ArrayList<Integer> ascending = new ArrayList<>();
        for(int i = 1 ; i<=n;i++){
            if(n % i == 0){
                ascending.add(i);  
            }
        }
        if(ascending.size() >= k ){
        return  ascending.get(k-1);
        }
        else  return -1;
    }
}