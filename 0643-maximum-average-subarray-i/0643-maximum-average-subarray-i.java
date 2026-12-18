class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double maxAvgSubarr = Double.NEGATIVE_INFINITY;

        int strtIdx = 0;
        int n = nums.length;
        int windowSum = 0;
        
        for(int endIdx = 0; endIdx < n; endIdx++){
            windowSum += nums[endIdx];

            // System.out.println(windowSum);

            if(endIdx - strtIdx + 1 == k){
                double newMaxSubarr = windowSum / (double) k;
                // System.out.println(maxAvgSubarr + " " + newMaxSubarr);
                maxAvgSubarr = Math.max(maxAvgSubarr, newMaxSubarr);

                // System.out.println(maxAvgSubarr);
                windowSum -= nums[strtIdx];
                strtIdx += 1;
            }
        }

        return maxAvgSubarr;

        /*
        // Solution 2:

        int maxAvgSubarr = Integer.MIN_VALUE;

        int strtIdx = 0;
        int n = nums.length;
        int windowSum = 0;
        
        for(int endIdx = 0; endIdx < n; endIdx++){
            windowSum += nums[endIdx];

            if(endIdx - strtIdx + 1 == k){
                int newMaxSubarr = windowSum;
                maxAvgSubarr = Math.max(maxAvgSubarr, newMaxSubarr);

                windowSum -= nums[strtIdx];
                strtIdx += 1;
            }
        }

        return (double) maxAvgSubarr / k;
        */
    }
}