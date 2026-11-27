class Solution {
    public List<List<String>> partition(String s) {
     List<List<String>> ans = new ArrayList<>();
     List<String> curr = new ArrayList<>();
     backtracking(s,0,ans,curr);
     return ans;
    }
    public List<List<String>> backtracking(String s, int start,List<List<String>> ans, List<String> curr){
        if(start==s.length()){
            ans.add(new ArrayList<>(curr));
            return ans;
        }
           
           for(int i = start;i<s.length();i++){
            String sub = s.substring(start,i+1);
            if(isPalindrome(sub)){
                curr.add(sub);
                backtracking(s,i+1,ans,curr);
                curr.remove(curr.size()-1);
            }
           }
           return ans;
    }
    public boolean isPalindrome(String s){
    int start = 0;
    int end = s.length()-1;
    while(start<end){
        if(s.charAt(start)!=s.charAt(end)){
            return false;
        }
        start++;
        end--;
    }
    return true;
    }
}
