class Solution {
    public int characterReplacement(String s, int k) {
        int count[]=new int[26];
        int left=0;
        int right=0;
        int maxlen=0;
        int maxfreq=0;
        while(right<s.length())
        {
            count[s.charAt(right)-'A']++;
            maxfreq=Math.max(maxfreq,count[s.charAt(right)-'A']);
            if((right-left+1)-maxfreq>k)
            {
                count[s.charAt(left)-'A']--;
                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
            right++;
        }
        return maxlen;
    }
}