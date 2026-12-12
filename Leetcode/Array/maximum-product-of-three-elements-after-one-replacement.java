class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long maxProd = 0;
        long currProd = (long) nums[0] * nums[1] * 100000;
        maxProd = Math.max(maxProd, Math.abs(currProd));
        currProd = (long) nums[n-1] * nums[n-2] * 100000;
        maxProd = Math.max(maxProd, Math.abs(currProd));
        currProd = (long) nums[0] * nums[n-1] * 100000;
        maxProd = Math.max(maxProd, Math.abs(currProd));   
        return maxProd;     
    }
}