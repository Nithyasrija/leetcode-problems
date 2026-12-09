class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
      int n = s.length();
      int m = sub.length();
      boolean[][] canReplace = new boolean[128][128];
      for (int i = 0; i < 128; i++){
        canReplace[i][i] = true;
      }
      for(char[] map : mappings){
        canReplace[map[0]][map[1]] = true;
      }
      for(int i = 0; i <= n - m; i++){
        boolean isMatch = true;
        for(int j = 0; j < m; j++){
            if(!canReplace[sub.charAt(j)][s.charAt(i + j)]){
                isMatch = false;
                break;
            }
        }
        if(isMatch){
            return true;
        }
      }
      return false;
    }
}