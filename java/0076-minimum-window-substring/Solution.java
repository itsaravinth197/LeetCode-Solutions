class Solution {
    public String minWindow(String s, String t) {
        int hash[]=new int[256];
        int l=0;
        int r=0;
        int count=0;
        int required=t.length();
        int minlen=Integer.MAX_VALUE;
        int start=-1;
        for(int i=0;i<t.length();i++)
        {
            hash[t.charAt(i)]++;
        }
        while(r<s.length())
        {
            if(hash[s.charAt(r)]>0)count++;
            hash[s.charAt(r)]--;
            while(count==required)
            {
                if(r-l+1<minlen)
                {
                    minlen=r-l+1;
                    start=l;
                }
                hash[s.charAt(l)]++;
                if(hash[s.charAt(l)]>0)count--;
                l++;
            }
            r++;
        }
        return start==-1?"":s.substring(start,start+minlen);
    }
}