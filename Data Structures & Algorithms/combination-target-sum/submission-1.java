class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currentList = new ArrayList<>();
        backtracking(nums,target,0,0,result, currentList);
      return result;  
    }
    public void backtracking(int[]arr, int target, int start,int currentSum ,List<List<Integer>> result, List<Integer> currentList){
      // the base condition to stop the recurrsion and contraints
      // base condition to stop the recurrsion after getting the list
      if(currentSum == target){
           result.add(new ArrayList(currentList));
           return;
      }
       // the constraint if we dont got the list 
       if(currentSum > target || start == arr.length){
        return;
       }

       // including the current element
       currentList.add(arr[start]);
       backtracking(arr,target,start,currentSum + arr[start],result,currentList);
       //not including the current element
       currentList.remove(currentList.size() - 1);
       backtracking(arr,target,start+1,currentSum,result,currentList);
    }
}
