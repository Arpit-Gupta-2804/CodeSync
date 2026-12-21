class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0; // sum is the result of the problem
        for(int i=0; i<nums.length; i++){
            long mi = Integer.MAX_VALUE;
            long mx = Integer.MIN_VALUE;
            for(int j=i; j<nums.length; j++){
                if(mi > nums[j]){
                    mi = nums[j];
                }
                if(mx < nums[j]){
                    mx = nums[j];
                } 
                sum += (mx - mi); 
            }   
        }
        return sum;
    }
}