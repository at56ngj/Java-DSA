class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length==0)return 0;
        TreeSet<Integer> tree=new TreeSet<>();
        for(int num:nums){
            tree.add(num);
        }
        int k=0;
        for(int val: tree){
            nums[k]=val;
            k++;
        }
        return k;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna