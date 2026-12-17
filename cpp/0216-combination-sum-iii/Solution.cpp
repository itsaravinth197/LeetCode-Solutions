class Solution {
public:
    void combSum(int size,int tar,int cur,vector<int>&temp,vector<vector<int>>&res){
        if(size==0 && tar==0){
            res.push_back(temp);
            return;
        }
        for(int i=cur;i<=9;i++){
            if(tar<0 || size==0){
                break;
            }
            temp.push_back(i);
            combSum(size-1,tar-i,i+1,temp,res);
            temp.pop_back();
        }
    }
    vector<vector<int>> combinationSum3(int k, int n) {
        vector<int>temp;
        vector<vector<int>>res;
        combSum(k,n,1,temp,res);
        return res;
    }
};