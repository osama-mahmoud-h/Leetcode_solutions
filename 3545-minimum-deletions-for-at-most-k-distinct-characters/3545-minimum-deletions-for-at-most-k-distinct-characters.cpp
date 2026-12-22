class Solution {
public:
    int minDeletion(string s, int k) {
        unordered_map<char, int> cnt;
        
        for(auto const &i: s){
            cnt[i]++;
        }
        vector<pair<char,int>>freq;
        for(auto const &i: cnt){
            freq.push_back(i);
        }
        
        sort(freq.begin(),freq.end(),[&](pair<char,int>&p1, pair<char,int>&p2){
            return p1.second < p2.second;
        });
        
        int ans = 0;
        int n =  freq.size();
        int i = 0;
        while(n > k and i < freq.size()){
            ans += freq[i++].second;
            n--;
        }
        
        return ans;
    }
};