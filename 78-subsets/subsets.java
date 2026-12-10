class Solution {
    public List<List<Integer>> subsets(int[] nums) {
         int n  = nums.length ; 
        List<List<Integer>> res = new ArrayList<>();
       
        for(int mask = 0 ; mask < (1<<n)   ; mask++){
            // (1<<n) mtlb 2 ki power n hai 
       List<Integer> subset = new ArrayList<>();
         for(int j = 0 ; j< n ;j++){
          if((mask & (1<<j))!=0){//ye ek checker hai number banata hai 
          subset.add(nums[j]);}
        }
        res.add(subset);
        }
        return res ;
    }
}