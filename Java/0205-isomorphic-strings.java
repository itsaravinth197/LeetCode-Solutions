class Solution {
    public boolean isIsomorphic(String s, String t) {
        int sTot[]=new int[256];
        int tTos[]=new int[256];
        for(int i=0;i<s.length();i++)
        {
            char a=s.charAt(i);
            char b=t.charAt(i);

        if(sTot[a]!=tTos[b])return false;

        sTot[a]=i+1;
        tTos[b]=i+1;
        }
        return true;
    }
}