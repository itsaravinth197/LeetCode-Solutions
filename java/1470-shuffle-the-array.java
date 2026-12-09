class Solution {
    public int[] shuffle(int[] nums, int n) {
        int x=nums.length;
        int k=0;
        int j=0;
        int res[]=new int[x];
        for(int i=0;i<x;i++)
        {
          if(i%2==0){
          res[i]=nums[j];
          j++;
          }
          else
          {
            res[i]=nums[n+k];
            k++;
          }
        }
        return res;
    }
}