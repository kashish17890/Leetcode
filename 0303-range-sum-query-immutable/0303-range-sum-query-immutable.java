class NumArray {
    int[] prefix;

    public NumArray(int[] nums) {
        prefix = new int[nums.length + 1];

        for(int idx = 0; idx < nums.length; idx++){
            prefix[idx + 1] = prefix[idx] + nums[idx];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}