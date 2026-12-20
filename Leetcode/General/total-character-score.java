class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int score = 0;
        int [] freq = new int [26];

        for(int i=0; i<word.length(); i++){
            freq[word.charAt(i) - 'a']++;
        }

        for(int i=0; i<chars.length(); i++){
            while(limits[i] > 0 && freq[chars.charAt(i) - 'a'] > 0){
                score++;
                limits[i]--;
                freq[chars.charAt(i) - 'a']--;
            }
        }
        return score;
    }
}