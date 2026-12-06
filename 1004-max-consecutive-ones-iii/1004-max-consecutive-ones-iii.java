class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int zero=0;
        int best=0;

        for(int right=0;right<nums.length;right++){
            if(nums[right]==0)zero++;
            while(zero>k){
                if(nums[left]==0){
                    zero--;
                }
                left++;
            }
            best=Math.max(best,right-left+1);
        }
        return best;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna