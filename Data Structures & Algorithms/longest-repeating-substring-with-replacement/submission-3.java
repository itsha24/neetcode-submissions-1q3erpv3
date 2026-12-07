class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> counts = new HashMap<>();
        int res = 0;
        int left = 0;
        int maxFreq = 0;

        for (int right = 0; right < s.length(); right++)
        {
            counts.put(s.charAt(right), counts.getOrDefault(s.charAt(right), 0) + 1);
            maxFreq = Math.max(maxFreq, counts.get(s.charAt(right)));

            while ((right - left + 1) - maxFreq > k)
            {
                counts.put(s.charAt(left), counts.getOrDefault(s.charAt(left), 0) - 1);
                left++;
            }

            res = Math.max(res, right - left + 1);
        }

        return res;
    }
}
