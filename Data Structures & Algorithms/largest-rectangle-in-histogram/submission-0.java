class Solution {
    public int largestRectangleArea(int[] heights) {
        
        int[]left = new int[heights.length];
        int[]right = new int[heights.length];
        Stack<Integer> s = new Stack<>();
        for(int i = heights.length-1;i>=0;i--){
            while(s.size()>0 && heights[s.peek()] >= heights[i]){
                s.pop();
            }
            right[i] = s.isEmpty() ? heights.length : s.peek();
            s.push(i);
        }

        while(!s.isEmpty()){
            s.pop();
        }
        for(int i = 0;i<heights.length;i++){
            while(s.size() > 0 && heights[s.peek()]>=heights[i]){
                s.pop();
            }
            left[i] = s.isEmpty() ? -1: s.peek();
            s.push(i);
        }

        int ans = 0;
        for(int i = 0;i<heights.length;i++){
            int widht = right[i] - left[i] - 1;
            int currArea = heights[i] * widht;
            ans = Math.max(ans,currArea);
        }
        return ans;
    }
}
