class Solution {
    public int longestEqualK(int[] arr, int k) {
        // code here
        int n = arr.length;
        int maxLen = 0;
        long windowSum = 0;
        int l = 0;
        
        Deque<Integer> dq = new ArrayDeque<>();
        for(int r = 0; r<n; r++){
            windowSum += arr[r];
            
            while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[r]){
                dq.pollLast();
            }
            
            dq.offerLast(r);
            
            while (l <= r && ((long) arr[dq.peekFirst()] * (r - l + 1) - windowSum) > k) {
                windowSum -= arr[l];

                            // If the maximum element is leaving the window, remove it from the front
                    if (dq.peekFirst() == l) {
                        dq.pollFirst();
                    }
                    l++;
            }

            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }
}