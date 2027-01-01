class Solution {
    public int maxArea(int[] heights) {
        // loop through array 

        // compare area if you moved left pointer vs right pointer
        // put final area to max area and return
        int left = 0;
    int right = heights.length - 1;
    int maxArea = 0; 
    while (left < right) {
        int currArea = Math.min(heights[right], heights[left]) * (right - left);
        if (currArea > maxArea) {
            maxArea = currArea;
        }
        if (heights[right] < heights[left]) {
            right--;
        }
        else {
            left++;
        }
    }
    return maxArea;
    }
}
