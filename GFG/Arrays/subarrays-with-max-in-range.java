class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        // code here
        return countAtMost(arr, r) - countAtMost(arr, l-1);
    }
    
    private int countAtMost(int [] nums, int k){
        int len = 0;
        int count = 0;
        for(int num : nums){
            if(num <= k){
                len++;
                count += len;
            }else{
                len = 0;
            }
        }
        return count;
    }
}