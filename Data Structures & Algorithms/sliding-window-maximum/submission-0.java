class Solution {
    public int max(int[]arr){
        int max = arr[0];
        for(int i = 0;i<arr.length;i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }
    public int[] maxSlidingWindow(int[] nums, int k) {
        int []result = new int[nums.length - k + 1];
        int resultIdx = 0;
        int windSize = k;
        for(int i = 0;i<=nums.length-k;i++){
            int[]newArr = new int[k];
            int windIdx = 0;
            int idx = i;
            while(windIdx<windSize && idx < nums.length){
              newArr[windIdx] = nums[idx];
              windIdx++; idx++;
            }

            result[resultIdx] = max(newArr);
            resultIdx++;
        }
        return result;
    }

}
