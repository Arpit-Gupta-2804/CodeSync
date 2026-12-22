class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            hm.put(s.charAt(i), hm.getOrDefault(s.charAt(i), 0) + 1);
        }
        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>(Map.Entry.comparingByValue());
        pq.addAll(hm.entrySet());

        int loop = hm.size() - k;
        int res = 0;

        while(loop > 0){
            Map.Entry<Character, Integer> ans = pq.poll();
            res += ans.getValue();
            loop--;
        }
        return res;
    }
}