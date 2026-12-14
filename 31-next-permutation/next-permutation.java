class Solution {
    public void nextPermutation(int[] nums) {
     
         int i = nums.length - 2 ;
      while(i>=0  && nums[i] >= nums[i+1] ){
        i-- ;
      }  
       if(i==-1){
     int left = 0;
     int right = nums.length-1;
     while(left<right){
       int  temp = nums[right] ;
       nums[right] =nums[left];
      nums[left] = temp ;
      left++;
      right--;
     }
     return;
       }
       int pivot = 0;
       if(i!=-1) {pivot = nums[i] ;}
       for(int j=  nums.length-1 ;j>i ; j--){
        if(nums[j]>pivot){
            nums[i]=nums[j];
            nums[j]=pivot ;
            break;
        }
       }

       int left = i+1 ;
       int right = nums.length  -1 ;
      while(left<right){
        int temp = nums[right];
        nums[right]=nums[left];
        nums[left] =temp;
        left++;
        right--;
      }
        }
    }
