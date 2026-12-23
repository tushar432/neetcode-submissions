class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        if(s1.length() > s2.length()) return false;

        char[] ss1 = s1.toCharArray(), ss2 = s2.toCharArray();

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];

        for(int i = 0; i<s1.length(); i++) {
           s1Count[ss1[i] - 'a']++ ;
           s2Count[ss2[i] - 'a']++ ;
        }

        int matches = 0;

        for(int i = 0; i<26; i++) {
            if(s1Count[i] == s2Count[i]) {
                matches++;
            }
        }

        int l = 0;

        for(int r = ss1.length; r<ss2.length; r++) {
            if(matches == 26) {
                return true;
            }

            s2Count[ss2[r] - 'a']++;
            if(s1Count[ss2[r] - 'a'] == s2Count[ss2[r] - 'a']) {
                matches++;
            } else if (s1Count[ss2[r] - 'a'] + 1 == s2Count[ss2[r] - 'a']) {
                matches--;
            }

            s2Count[ss2[l] - 'a']--;
            if(s1Count[ss2[l] - 'a'] == s2Count[ss2[l] - 'a']) {
                matches++;
            } else if (s1Count[ss2[l] - 'a'] - 1 == s2Count[ss2[l] - 'a']){
                matches--;
            }
            l++;
        }

        return matches == 26;
    }
}
