class Solution {
    public int[] twoSum(int[] nums, int target) {


      // for storing answer 
        int []ans= new int[2];

        //start with first indix and find first answer
        for(int i=0; i<nums.length; i++){
           //start with second indix and find second answer
            for(int j = i+1; j<nums.length; j++){
                // some of indiece element
                if(nums[i]+nums[j] == target){

                    // ye ans ko update kare ga 
                    ans[0]=i; 
                    ans[1]=j;

                    return ans;
                }
            }
            
        }
        return ans;

        
    }
}
