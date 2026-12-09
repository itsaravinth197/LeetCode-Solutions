class Solution {
    public List<String> buildArray(int[] target, int n) {
        ArrayList<String> alist=new ArrayList();
        int j=0;
        for(int i=1;i<=n;i++)
        {
            alist.add("Push");
            if(target[j]==i){
               j++;
               if(j==target.length) break;
            }
            else
            {
                alist.add("Pop");
            }
        }
        return alist;
    }
}