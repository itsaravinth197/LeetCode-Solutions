class Solution {
public:
    int minimumBuckets(string hamsters) {
        int res=0,n=hamsters.size();
        for(int i=0;i<hamsters.size();i++){
            if(hamsters[i]=='H'){
                if(i!=n-1 && hamsters[i+1]=='.'){
                    res++;
                    i+=2;
                }
                else if(i!=0 && hamsters[i-1]=='.'){
                    res++;
                }
                else
                    return -1;
            }
        }
        return res;
    }
};