class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int indexMaxFre = 0;
        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            Character c = s.charAt(right);
            int index = c - 'A';
            count[index]++;

            if (count[index] > count[indexMaxFre]) {
                indexMaxFre = index;
            }

            int length = right - left + 1;
            if (length - count[indexMaxFre] <= k)
                max = Math.max(max, length);

            if (length - count[indexMaxFre] > k) {
                Character cLeft = s.charAt(left);
                count[cLeft - 'A']--;
                left++;
            }
        }

        return max;
    }
}
