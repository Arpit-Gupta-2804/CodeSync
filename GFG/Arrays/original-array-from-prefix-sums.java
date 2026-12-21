class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        
        for(int i=presum.length - 1; i>0; i--){
            res.add(0, presum[i] - presum[i-1]);
        }
        res.add(0, presum[0]);
        return res;
    }
}