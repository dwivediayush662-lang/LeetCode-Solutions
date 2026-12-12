class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        long limit = 100000; // 10^5
        
        // Case 1: Replace one number with +100000, pair with two largest numbers
        long case1 = limit * nums[n - 1] * nums[n - 2];
        
        // Case 2: Replace one number with +100000, pair with two smallest (negative) numbers
        long case2 = limit * nums[0] * nums[1];
        
        // Case 3: Replace one number with -100000, pair with largest and smallest numbers
        long case3 = -limit * nums[n - 1] * nums[0];
        
        // Case 4 & 5: Original top products (in case n == 3 and existing values exceed 10^5)
        long case4 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
        long case5 = (long) nums[0] * nums[1] * nums[n - 1];
        
        long ans = Math.max(case1, Math.max(case2, case3));
        ans = Math.max(ans, Math.max(case4, case5));
        
        return ans;
    }
}