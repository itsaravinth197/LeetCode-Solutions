class Solution {int min,max;
    public int gcd(int a,int b)  
    {
        if(b==0)
        return a;
        else
        return gcd(b,a%b);
    }
    public int findGCD(int[] nums) {
    min=nums[0];
    max=nums[0];  
     for(int i=0;i<nums.length;i++)
    {
        if(nums[i]>max)
        max=nums[i];
        else if(nums[i]<min)
        min=nums[i];
    }
    return gcd(max,min);
    }
}