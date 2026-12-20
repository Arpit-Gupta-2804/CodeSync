class Solution {
    public long extremumRatioSum(int[] nums) {
        long res = 0;
        int j = 1;
        int i = 0;
        while(j < nums.length){
            if(nums[j] == nums[i]){
                res += (j - i);
                j++;
            }else{
                i = j;
                j++;
            }
        }
        res += nums.length;
        return res;
    }
}