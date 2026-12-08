class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int minIndex = 0;
        int minDiff = Integer.MAX_VALUE;
        
        // Use long to prevent integer overflow (n <= 10^5, nums[i] <= 10^5)
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        long prefixSum = 0;
        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long suffixSum = totalSum - prefixSum;
            
            // Calculate left and right averages
            int leftAvg = (int) (prefixSum / (i + 1));
            int rightAvg = (i == n - 1) ? 0 : (int) (suffixSum / (n - 1 - i));
            
            int currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less than (<) ensures we keep the smallest index on ties
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
