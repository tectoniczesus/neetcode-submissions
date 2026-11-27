class Solution {
    public boolean hasDuplicate(int[] nums) {
          List<Integer> list1 = new ArrayList<>();
       for(int n: nums){
        if(!list1.contains(n)){
            list1.add(n);
        }
       }
       if(list1.size() == nums.length){
        return false;
       }
       else{
        return true;
       }
    }
}