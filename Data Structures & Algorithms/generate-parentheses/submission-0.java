class Solution {
    
    public List<String> generateParenthesis(int n) {
      List<String> ans = new ArrayList<>();
    backtracking(n,0,0,"",ans);
    return ans;
    }
    public List<String> backtracking(int n,int open, int close,String curr, List<String>ans){
     if(curr.length()==n*2){
        ans.add(curr);
        return ans;
     }
     if(open<n){
        backtracking(n,open+1,close,curr+"(",ans);
     }
     if(close<open){
        backtracking(n,open,close+1,curr+")",ans);
     }
     return ans;
    }

}
