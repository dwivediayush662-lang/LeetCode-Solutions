class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int sLen = s.length();
        int subLen = sub.length();
        
        
        if (subLen > sLen) {
            return false;
        }
        
        
        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings) {
            char oldChar = map[0];
            char newChar = map[1];
            canMap[oldChar][newChar] = true;
        }
        
        for (int i = 0; i <= sLen - subLen; i++) {
            boolean isMatch = true;
            
            
            for (int j = 0; j < subLen; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
              
                if (sChar != subChar && !canMap[subChar][sChar]) {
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