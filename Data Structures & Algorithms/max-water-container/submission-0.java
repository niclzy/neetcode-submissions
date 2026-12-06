class Solution {
    public int maxArea(int[] heights) {
        int ans = 0;
        int p1 = 0, p2 = heights.length - 1;

        while (p1 < p2) {
            int area = Math.min(heights[p1], heights [p2]) * (p2 - p1);
            ans = Math.max(ans, area);

            if (heights[p1] <= heights[p2]) {
                p1++;
            } else {
                p2--;
            }

            if (p1 == p2) {
                return ans;
            }
        }

        return ans;    
    }
}
