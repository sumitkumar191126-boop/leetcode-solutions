class Solution {
    public List<Integer> majorityElement(int[] nums) {
         List<Integer> lol = new ArrayList<>();
        int n = nums.length ;
      
        int compare = n/3;
        for(int i = 0;i<n;i++){
              int count = 0;
            int max=nums[i];
             for(int j = 0;j<n;j++){
                if(nums[j]==max){
                    count++;
                }
             }
               if(count > compare && !lol.contains(max)  ){
                lol.add(max);
             }
           
        }
        return lol ;
    }
}