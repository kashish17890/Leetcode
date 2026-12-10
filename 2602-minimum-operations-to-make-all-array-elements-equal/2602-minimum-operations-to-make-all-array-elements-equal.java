
import java.util.*;

class Solution {
    public List<Long> minOperations(int[] nums, int[] queries) {
        Arrays.sort(nums);

        int n = nums.length;
        long[] prefix = new long[n + 1];

        for(int idx = 0; idx < n; idx++) {
            prefix[idx + 1] = prefix[idx] + nums[idx];
        }

        List<Long> ans = new ArrayList<>();

        for(int x : queries) {
            int low = 0;
            int high = n;

            while(low < high) {
                int mid = low + (high - low) / 2;

                if(nums[mid] < x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }

            int idx = low;

            long left = (long)x * idx - prefix[idx];

            long right = (prefix[n] - prefix[idx])
                         - (long)x * (n - idx);

            ans.add(left + right);
        }

        return ans;
    }
}
