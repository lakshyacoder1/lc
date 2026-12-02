class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int area = 0;
        int maxArea = 0;

        while (i < j) {

            // 1. Calculate current area
            area = (j-i)*Math.min(height[i],height[j]);

            // 2. Update maxArea
            if(area>maxArea){
                maxArea = area;
            }

            // 3. Move the smaller pointer
            if(height[j]>height[i]){
                i++;
            } else j--;

        }
        return maxArea;
    }
}