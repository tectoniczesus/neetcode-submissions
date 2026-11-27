class Solution {
    public int maxArea(int[] heights) {
        int i = 0;
        int j = heights.length - 1;
        int maxArea = 0;
        while(i<j){
            int l = Math.min(heights[i], heights[j]);
            int w = j-i;
            int area = l * w;
            maxArea = Math.max(maxArea,area);

            if(heights[i] < heights[j]){
                i++;
            }else{
                j--;
            }
        }
        return maxArea;
    }
}
