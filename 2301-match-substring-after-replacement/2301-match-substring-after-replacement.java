class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII characters fit within 0-127
        boolean[][] canReplace = new boolean[128][128];
        
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int k = sub.length();
        
        // Slide window of size k across string s
        for (int i = 0; i <= n - k; i++) {
            boolean isMatch = true;
            
            for (int j = 0; j < k; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                // Characters must match directly or via a valid one-step mapping
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}
