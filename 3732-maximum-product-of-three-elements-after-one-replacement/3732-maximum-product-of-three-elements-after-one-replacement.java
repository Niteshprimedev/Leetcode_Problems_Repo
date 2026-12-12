class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long maxVal = (long) Math.pow(10, 5);
        
        Arrays.sort(nums);
        //int maxVal = Arrays.stream(nums).max();
        //int minVal = Arrays.stream(nums).min();

        long maxProd = Long.MIN_VALUE;
        
        long firstEl = nums[0];
        long lastEl = nums[n - 1];

        maxProd = Math.max(maxProd, Math.abs((firstEl * lastEl)) * maxVal);

        // System.out.println(firstEl * lastEl + " " + maxProd);
        
        lastEl = nums[1];
        maxProd = Math.max(maxProd, Math.abs((firstEl * lastEl)) * maxVal);

        firstEl = nums[n - 2];
        lastEl = nums[n - 1];
        maxProd = Math.max(maxProd, Math.abs((firstEl * lastEl)) * maxVal);

        return maxProd;
    }
}