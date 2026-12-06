class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int p1 = 0, p2 = height.length - 1;
        int leftMax = height[p1], rightMax = height[p2];
        int ans = 0;

        while (p1 < p2) {
            if (leftMax < rightMax) {
                p1++;
                leftMax = Math.max(leftMax, height[p1]);
                ans += leftMax - height[p1];
            } else {
                p2--;
                rightMax = Math.max(rightMax, height[p2]);
                ans += rightMax - height[p2]; 
            }
        }
        return ans;   
    }
}
