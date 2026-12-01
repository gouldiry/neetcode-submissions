public class Solution {
    public int maxArea(int[] heights) {
        int area = 0;
        int res = 0;
        int left = 0;
        int right = heights.length - 1;
        while(left <= right){
            area = Math.min(heights[left], heights[right]) * (right - left);
            if(heights[left] < heights[right]){
                left++;
            } else{
                right--;
            }
            res = Math.max(res, area);
        }
        return res;
    }
}