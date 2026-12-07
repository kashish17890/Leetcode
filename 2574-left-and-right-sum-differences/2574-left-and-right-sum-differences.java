
class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;

        int[] leftSum = new int[n];
        int[] rightSum = new int[n];
        int[] answer = new int[n];

        for(int idx = 1; idx < n; idx++) {
            leftSum[idx] = leftSum[idx - 1] + nums[idx - 1];
        }

        for(int idx = n - 2; idx >= 0; idx--) {
            rightSum[idx] = rightSum[idx + 1] + nums[idx + 1];
        }

        for(int idx = 0; idx < n; idx++) {
            answer[idx] = Math.abs(leftSum[idx] - rightSum[idx]);
        }

        return answer;
    }
}
