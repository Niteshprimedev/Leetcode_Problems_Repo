class Solution {
    public int maxArea(int[] height) {
        int containerWithMostWater = 0;

        int leftP = 0;
        int rightP = height.length - 1;

        int maxLeftBoundary = height[leftP];
        int maxRightBoundary = height[rightP];

        while(leftP < rightP){
            maxLeftBoundary = Math.max(maxLeftBoundary, height[leftP]);
            maxRightBoundary = Math.max(maxRightBoundary, height[rightP]);

            int minHeight = Math.min(maxLeftBoundary, maxRightBoundary);
            int maxWidth = rightP - leftP;

            int newContainerWithMostWater = minHeight * maxWidth;
            containerWithMostWater = Math.max(containerWithMostWater, newContainerWithMostWater);

            if(maxLeftBoundary <= maxRightBoundary){
                leftP += 1;
            }
            else{
                rightP -= 1;
            }
        }
        
        return containerWithMostWater;
    }
}