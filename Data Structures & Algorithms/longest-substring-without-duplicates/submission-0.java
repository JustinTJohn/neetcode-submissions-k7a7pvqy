class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] window = new int[128];
        int maxLen = 0;

        int left = 0;
        for(int right=0; right<s.length(); right++){
            char r = s.charAt(right);
            window[r]++;
            
            while(window[r] > 1){
                char l = s.charAt(left);
                window[l]--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
