class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
       Arrays.sort(candidates);
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> curr = new ArrayList<>();
        return backtracking(candidates,target,0,ans,curr);   
    }
   public List<List<Integer>> backtracking(int[]candidates,int target,
   int start, List<List<Integer>> ans, List<Integer> curr){
    if(target==0){
        ans.add(new ArrayList<>(curr));
        return ans;
    }
    if(target<0) return ans;
    for(int i =start;i<candidates.length;i++){
        if(candidates[i]> target) break;
        if(i>start && candidates[i]==candidates[i-1]) continue;
        curr.add(candidates[i]);
        backtracking(candidates,target-candidates[i],i+1,
        ans,curr);
        curr.remove(curr.size()-1);
    }

    return ans;


   }
}
