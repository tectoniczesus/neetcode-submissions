class Solution {
    public int trap(int[] height) {
        int ans = 0;
        int[]lMax = new int[height.length];
        lMax[0] = height[0];
        int[]rMax = new int[height.length];
         rMax[height.length-1] = height[height.length-1];
         for(int i = 1;i<height.length;i++){
            lMax[i] = Math.max(lMax[i-1],height[i]);
         }
         for(int i = height.length-2;i>=0;i--){
            rMax[i] = Math.max(rMax[i+1],height[i]);
         }
         for(int i = 0;i<height.length;i++){
            ans += Math.min(lMax[i],rMax[i]) - height[i];
         }

         return ans;
    }
}
