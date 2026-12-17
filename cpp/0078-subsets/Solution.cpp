class Solution {
public:
    void rec(int idx,int n,vector<int>&temp,vector<int>nums,vector<vector<int>>&res){
        if(idx>=n){
            res.push_back(temp);
            return;
        }
        temp.push_back(nums[idx]);
        rec(idx+1,n,temp,nums,res);
        temp.pop_back();
        rec(idx+1,n,temp,nums,res);
    }
    vector<vector<int>> subsets(vector<int>& nums) {
        vector<vector<int>>res;
        int n=nums.size();
        vector<int>temp;
        rec(0,n,temp,nums,res);
        return res;
    }
};