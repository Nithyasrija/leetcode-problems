class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] pref = new int[n];
        int[] suff = new int[n];
        pref[0] = 1;
        for(int i = 1; i < n; i++){
            pref[i] = (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                      ? pref[i - 1] + 1 : 2;
        }
        suff[n - 1] = 1;
        for(int i = n - 2; i >= 0; i--){
            suff[i] = (i <= n - 3 && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1])
                     ? suff[i + 1] + 1 : 2;
        }
        int best = Math.max(suff[1] + 1, pref[n - 2] + 1);
        for(int i = 1; i < n - 1; i++){
            best = Math.max(best, Math.max(pref[i - 1] + 1, suff[i + 1] + 1));
            int gap = nums[i + 1] - nums[i - 1];
            if(gap % 2 == 0){
                int step = gap / 2;
                int merged = 3;
                if(i >= 2 && nums[i - 1] - nums[i - 2] == step) merged += pref[i - 1] - 1;
                if(i <= n - 3 && nums[i + 2] - nums[i + 1] == step) merged += suff[i + 1] - 1;
                best = Math.max(best, merged);
            }
        }
        return best;
    }
}