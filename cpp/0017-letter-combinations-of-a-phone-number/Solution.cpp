class Solution {
public:
    void comb(int idx,string &temp,vector<string>&res,string digits){
        if(idx==digits.size()){
            res.push_back(temp);
            return;
        }
        int digit=digits[idx]-'0';
        if(digit<=6){
            for(int i=(digit-2)*3;i<(digit-2)*3+3;i++){
                temp.push_back('a'+i);
                comb(idx+1,temp,res,digits);
                temp.pop_back();
            }
        }
        else if(digit==7){
            for(int i=0;i<4;i++){
                temp.push_back('p'+i);
                comb(idx+1,temp,res,digits);
                temp.pop_back();
            }
        }
        else if(digit==8){
            for(int i=0;i<3;i++){
                temp.push_back('t'+i);
                comb(idx+1,temp,res,digits);
                temp.pop_back();
            }
        }
        else{
            for(int i=0;i<4;i++){
                temp.push_back('w'+i);
                comb(idx+1,temp,res,digits);
                temp.pop_back();
            }
        }
    }
    vector<string> letterCombinations(string digits) {
        vector<string>res;
        string s="";
        comb(0,s,res,digits);
        return res;
    }
};