/*class Solution {
    public int singleNumber(int[] nums) {
     int n= nums.length;
     int max  = 0;
     for(int i = 0 ; i<n ;i++){
        int count = 0;
        for(int j= 0;j<n;j++){
            if(nums[j]==nums[i]){
                count++;
            }
        }
        if(count ==1){
             max=nums[i];
        }
     }   
     return max;
    }
} */


class Solution {
    public int singleNumber(int[] nums) {

        int ones = 0;
        int twos = 0;

        for (int num : nums) {

            ones = (ones ^ num) & ~twos;

            twos = (twos ^ num) & ~ones;
        }

        return ones;
    }
}
