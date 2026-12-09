class Solution {
    public boolean checkString(String s) {
        int n=s.indexOf('b');
        if (n==-1) return true;
        for(int i=n;i<=s.length()-1;i++)
        {
            if (s.charAt(i)=='a')
             return false;
        }
        return true;
    }
}