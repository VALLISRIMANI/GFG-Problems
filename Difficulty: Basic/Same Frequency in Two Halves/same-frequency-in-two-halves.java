class Solution {
    public boolean halvesMatch(String s) {
        // code here
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        int half = s.length() / 2;

        for (int i = 0; i < half; i++) {
            freq1[s.charAt(i) - 'a']++;
        }

        for (int i = s.length() - half; i < s.length(); i++) {
            freq2[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }

        return true;
    }
}