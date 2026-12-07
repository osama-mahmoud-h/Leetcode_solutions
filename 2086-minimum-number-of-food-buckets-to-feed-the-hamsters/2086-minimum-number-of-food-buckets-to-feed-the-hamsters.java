
class Solution {
    private boolean canBeFeeded(int cur_idx, char[] hamsters) {
        char prev = hamsters[cur_idx - 1] , next = hamsters[cur_idx + 1];
        return !( hamsters[cur_idx] == 'H' && prev == 'H' && next == 'H' );
    }
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        hamsters = "H" + hamsters + "H";
        int ans = 0;
        char[] chars = hamsters.toCharArray();

        for (int i = 1; i < n+1; i++) {
            char cur = chars[i];
            if(cur == 'H'){
                if(!canBeFeeded(i, chars))
                    return -1;
                else if( chars[i - 1] == 'B'){
                  //  System.out.println("chars[i - 1] == 'B' : "+ chars[i - 1]);
                }
                else if (chars[i + 1] == 'H'){ // prev are  .
                    ans++;
                  //  System.out.println("chars[i + 1] == 'H' : "+ chars[i + 1]);
                }
                else if ( chars[i + 1] == '.'){
                    chars[i + 1] = 'B';
                    ans++;
                   // System.out.println("chars[i + 1] == '.' : "+ chars[i + 1]);
                }

            }
        }

        return ans;
    }
}