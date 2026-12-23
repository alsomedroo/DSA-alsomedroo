
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] l = new int[n];
        int[] r = new int[n];

        for (int i = 0; i < n; i++) {
            l[i] = 1;
            if (i > 0 && nums[i] >= nums[i - 1]) {
                l[i] = l[i - 1] + 1;
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            r[i] = 1;
            if (i < n - 1 && nums[i] <= nums[i + 1]) {
                r[i] = r[i + 1] + 1;
            }
        }
        int ans = 1;
        for (int i = 0; i < n; i++) {
            int ll = i > 0 ? l[i - 1] : 0;
            int rr = i < n - 1 ? r[i + 1] : 0;
            ans = Math.max(ans, Math.max(ll, rr) + 1);
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, ll + rr + 1);
            }
        }

        return ans;
    }
}
