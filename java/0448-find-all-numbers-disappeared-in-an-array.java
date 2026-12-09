class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length;
        int freq[]=new int[n+1];
        ArrayList alist=new ArrayList();
        int k=0;
        for(int i=0;i<n;i++)
        {
            freq[nums[i]]++;
        }
        for(int i=1;i<=n;i++)
        {
           if(freq[i]==0) alist.add(i);
        }
        return alist;
    }
}