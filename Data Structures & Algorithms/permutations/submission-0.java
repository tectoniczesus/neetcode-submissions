class Solution {
    public List<List<Integer>> permute(int[] nums) {
         List<List<Integer>> ans = new ArrayList<>();
         List<Integer> curr = new ArrayList<>();
         boolean[]used = new boolean[nums.length];
         backtracking(nums,nums.length,ans,curr,used);
         return ans;
    }
    public List<List<Integer>> backtracking(int[]nums,int length,List<List<Integer>> ans,List<Integer> curr, boolean[]used){
    if(curr.size()==length){
        ans.add(new ArrayList<>(curr));
        return ans;
    }
    for(int i = 0;i<nums.length;i++){
        if(used[i]) continue;
        if(i>0 && nums[i]==nums[i-1]&&!used[i-1]) continue;
        used[i]=true;
        curr.add(nums[i]);
        backtracking(nums,length,ans,curr,used);
        curr.remove(curr.size()-1);
        used[i] = false;
    }
    return ans;
    }
}
