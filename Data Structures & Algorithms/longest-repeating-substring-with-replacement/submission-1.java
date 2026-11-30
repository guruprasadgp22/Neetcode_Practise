class Solution {
    public int characterReplacement(String s, int k) {
        int[] lastSeen = new int[26];

        int max = 0;
        int left = 0;
        int maxFreq = 0;
        for(int right =0; right < s.length();right++) {
            int idx = s.charAt(right) - 'A';
            lastSeen[idx]++;
            maxFreq = Math.max(maxFreq, lastSeen[idx]);

            while((right - left + 1) - maxFreq > k) {
                lastSeen[s.charAt(left) - 'A']--;
                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}
