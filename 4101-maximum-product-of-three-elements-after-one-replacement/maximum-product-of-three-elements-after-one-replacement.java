class Solution {
    public long maxProduct(int[] nums) {
        long maxi = Math.abs(nums[0]);
        long smaxi = Integer.MIN_VALUE;

        for(int i = 1; i<nums.length; i++) {
            long val = Math.abs(nums[i]);
            if(val > maxi) {
                smaxi = maxi;
                maxi = val;
            } else if (val > smaxi) {
                smaxi = val;
            }
        }

        long res = maxi * smaxi * 100000;
        return res;
    }
}