class NumArray {

    private int[] prefixSum;

    public NumArray(int[] nums) {
        int n = nums.length;
        prefixSum = new int[n + 1];

        for(int idx = 1; idx <= n; idx++){
            prefixSum[idx] = prefixSum[idx - 1] + nums[idx - 1];
        }
    }
    
    public int sumRange(int left, int right) {
        int rangeSum = prefixSum[right + 1] - prefixSum[left];
        return rangeSum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */