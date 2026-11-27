class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
     List<List<Integer>> result = new ArrayList<>();
     List<Integer> currentList = new ArrayList<>();
     backtracking2(nums,target,0,result,currentList);
     return result;

    }
    public void backtracking2(int[]arr, int target, int start, List<List<Integer>> result, List<Integer> currentList){
        // base case and constraints
        // base case to get the answer
        if(target==0){
            result.add(new ArrayList<>(currentList));
            return;
        }
        // constraints to stop the case if no result found
        if(target < 0 || start >= arr.length){
            return;
        }
        // including the current elements
          currentList.add(arr[start]);
        backtracking2(arr,target-arr[start], start,result,currentList);
        //excluding the current elements
       currentList.remove(currentList.size()-1);
       backtracking2(arr,target,start+1,result,currentList);
    }
}
