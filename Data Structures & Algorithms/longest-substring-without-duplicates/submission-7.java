class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> keys = new HashSet<>();

        char[] str = s.toCharArray();

        int l = 0, r = 0, max = 0;

        while (r < s.length()) {
            if (!keys.contains(str[r])) {
                max = (r - l + 1) > max ? (r - l + 1) : max;
            } else {
                while (keys.contains(str[r])) {
                    keys.remove(str[l]);
                    l++;
                }
            }

            keys.add(str[r]);

            r++;
        }

        return max;
    }
}
