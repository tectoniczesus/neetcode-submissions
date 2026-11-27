class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];//slow = 1
        int fast = nums[0];//fast = 1
        do{
            slow = nums[slow]; // slow = 4
            fast = nums[nums[fast]];//fast = 4

        }while(slow!=fast);
        slow = nums[0];// slow = 1, fast = 2
        while(slow!=fast){//1!=4,2!=4,3!=4,4=4 
            slow = nums[slow];//slow = 1,slow=2,slow=3,slow = 4
            fast =nums[fast];//fast = 4,fast=4,fast = 4,fast = 4
        }
        return slow;

    }
}
