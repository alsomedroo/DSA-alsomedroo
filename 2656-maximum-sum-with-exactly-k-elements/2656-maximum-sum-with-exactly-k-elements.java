class Solution {
    public int maximizeSum(int[] nums, int k) {
        int n = nums.length;
        int m = nums[0];
        for(int x: nums)m = Math.max(x,m);
        int ans = 0;
        while(k-->0){
            ans+=m;
            m++;
        }
        return ans;
    }
}