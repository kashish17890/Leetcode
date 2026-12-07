class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            // Only process positions containing a hamster
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedy choice: Try placing a bucket to the right (i + 1)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Skip i + 1 (the bucket) and i + 2 (already fed if it's a hamster)
                    i += 2; 
                } 
                // 2. Fallback: Place a bucket to the left (i - 1) if right is blocked
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
