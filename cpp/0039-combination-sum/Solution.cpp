class Solution {
public:
    void combSum(int idx,int n,vector<int>&temp,const vector<int>&arr,vector<vector<int>>&res,int sum,int target){
        if(sum>=target){
            if(sum==target){
                res.push_back(temp);
            }
            return;
        }
        if(idx==n){
            return;
        }
        sum+=arr[idx];
        temp.push_back(arr[idx]);
        combSum(idx,n,temp,arr,res,sum,target);
        sum-=arr[idx];
        temp.pop_back();
        combSum(idx+1,n,temp,arr,res,sum,target);
    }
    vector<vector<int>> combinationSum(vector<int>& candidates, int target) {
        vector<int>temp;
        vector<vector<int>> res;
        int sum=0;
        combSum(0,candidates.size(),temp,candidates,res,sum,target);
        return res;
    }
};