class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int maxFre = 0;
        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            int index = s.charAt(right) - 'A';
            count[index]++;

            maxFre = Math.max(maxFre, count[index]);

            int length = right - left + 1;

            if (length - maxFre > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}